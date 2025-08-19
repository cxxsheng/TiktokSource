package Y;

import X.C0FF8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes54.dex */
public class AOSubscribeS360S0200000_8 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<IMUser>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$1(AOSubscribeS360S0200000_8 aOSubscribeS360S0200000_8, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            String str = "[" + StringsKt___StringsKt.dropLast((String) ((Ref.ObjectRef) aOSubscribeS360S0200000_8.l0).element, 1) + ']';
            DetailFeedManager.LIZ.getClass();
            BatchDetailList batchDetailListQueryBatchAweme = DetailFeedManager.LIZ().queryBatchAweme(str, "", "", "");
            if (batchDetailListQueryBatchAweme.getItems() != null) {
                ((List) aOSubscribeS360S0200000_8.l1).remove(0);
                List list = (List) aOSubscribeS360S0200000_8.l1;
                List<Aweme> items = batchDetailListQueryBatchAweme.getItems();
                Intrinsics.checkNotNull(items);
                list.addAll(0, items);
            }
            it.onNext((List) aOSubscribeS360S0200000_8.l1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.changemusic.ProfileChangeMusicTask$getWholeAwemeList$2", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }

    public static final void subscribe$0(AOSubscribeS360S0200000_8 aOSubscribeS360S0200000_8, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0FF8 c0ff8 = new C0FF8();
        List list = (List) aOSubscribeS360S0200000_8.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String secUid = ((ChatBot) it.next()).getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            arrayList.add(secUid);
        }
        c0ff8.LIZ.LIZLLL = arrayList;
        c0ff8.LIZ.LJ = "ConversationExt-getAllAIImUser";
        if (Intrinsics.areEqual((Boolean) aOSubscribeS360S0200000_8.l1, Boolean.TRUE)) {
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        }
        List<IMUser> listLJIJ = IMUserRepository.LJIJ(c0ff8.LIZ);
        if (listLJIJ != null && !listLJIJ.isEmpty()) {
            emitter.onNext(listLJIJ);
            emitter.onComplete();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wwwwww bot getAIImUser is null, bot is ");
            sb.append((List) aOSubscribeS360S0200000_8.l0);
            emitter.onError(new Exception(StringBuilderCache.release(sb)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AOSubscribeS360S0200000_8(Object obj, List<ChatBot> list, Boolean bool) {
        this.$t = bool;
        this.l0 = obj;
        this.l1 = list;
    }
}
