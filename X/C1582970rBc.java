package X;

import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.text.Spannable;
import android.util.Base64;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationRequest;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import me.drakeet.multitype.Items;

/* renamed from: X.0rBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582970rBc extends AbstractC1581920r9v {
    public final float c;
    public float d;
    public final Long e;
    public final long f;
    public final FrameLayout g;
    public final RecyclerView h;
    public final C849740XEz i;
    public C1583100rBp j;
    public Disposable k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Integer> f3458m;
    public ManyAnimator.Controller n;
    public ManyAnimator.Controller o;
    public final Function0<Boolean> p;
    public long q;
    public boolean r;

    public final void LJII() {
        if (this.g.getVisibility() == 0) {
            ManyAnimator.Controller controller = this.o;
            if (controller != null) {
                controller.LIZ();
            }
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 703);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS916S0100000_32, C1610470rty.LIZ());
            controllerLIZIZ.LIZ.start();
            this.o = controllerLIZIZ;
        }
    }

    public final void LJIIIZ(List<? extends C1581080r8Z> list) {
        String string;
        String string2;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C1581080r8Z) it.next()).LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getEntranceType(...)");
                arrayList.add(strLIZ);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                Spannable spannable = ((C1581080r8Z) it2.next()).LJ;
                if (spannable == null || (string2 = spannable.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                    string = "";
                }
                arrayList2.add(string);
            }
            C1576990r1y.LJ(list, arrayList, ((C1581080r8Z) CollectionsKt___CollectionsKt.first((List) list)).LJFF, ((C1581080r8Z) CollectionsKt___CollectionsKt.first((List) list)).LJI, this.b.LJIIJ, arrayList2, ((C1581080r8Z) CollectionsKt___CollectionsKt.first((List) list)).LJII);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582970rBc(View container, AbstractC1582200rAN bridges) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        super(container, bridges);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        this.c = UtilityKotlinExtentionsKt.LJIIIZ(45);
        this.e = new SettingKey<Long>() { // from class: X.04VR
        }.getValue();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        long id = 0;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(bridges.LJJIJLIJ(), 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        }
        this.f = id;
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._4_v_res_0x7f0acaf4);
        this.h = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._4_w_res_0x7f0acaf5);
        this.i = new C849740XEz();
        this.f3458m = (List) new SettingKey<List<? extends Integer>>() { // from class: X.01jw
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        this.p = new ALambdaS863S0100000_32(bridges, 252);
        this.r = true;
    }

    public final Observable LJIIIIZZ(long j, String str) {
        if (this.p.invoke().booleanValue() && (!StringsKt__StringsKt.isBlank(str))) {
            WordAssociationRequest wordAssociationRequest = new WordAssociationRequest();
            wordAssociationRequest.LIZ = this.f;
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            wordAssociationRequest.LIZIZ = Base64.encodeToString(bytes, 2);
            Observable observableOnErrorResumeNext = wordAssociationRequest.LIZ().map(new AFunctionS464S0100000_32((Function1) new ALambdaS31S0000100_32(j, 3), 26)).doOnError(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 704), 311)).onErrorResumeNext(Observable.empty());
            Intrinsics.checkNotNull(observableOnErrorResumeNext);
            return observableOnErrorResumeNext;
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0rBi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII();
            }
        });
        Observable observableEmpty = Observable.empty();
        Intrinsics.checkNotNull(observableEmpty);
        return observableEmpty;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJ(String str, boolean z, long j, List list) {
        String string;
        String string2;
        List<?> list2 = this.i.a;
        if (!(list2 instanceof List)) {
            list2 = null;
        }
        if (list2 != null && !list2.isEmpty()) {
            LJIIIZ(list2);
        }
        Items items = new Items();
        items.addAll(list);
        C849740XEz c849740XEz = this.i;
        c849740XEz.a = items;
        c849740XEz.notifyDataSetChanged();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strLIZ = ((C1581080r8Z) it.next()).LIZ();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getEntranceType(...)");
            arrayList.add(strLIZ);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Spannable spannable = ((C1581080r8Z) it2.next()).LJ;
            if (spannable == null || (string2 = spannable.toString()) == null || (string = StringsKt__StringsKt.trim((CharSequence) string2).toString()) == null) {
                string = "";
            }
            arrayList2.add(string);
        }
        long jCurrentTimeMillis = 0;
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        }
        C1576990r1y.LJFF(list, arrayList, z, str, jCurrentTimeMillis, arrayList2, this.b.LJIIJ);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (Intrinsics.areEqual(((C1581080r8Z) it3.next()).LIZ(), "member_emoji")) {
                    C1576990r1y c1576990r1y = C1576990r1y.LIZ;
                    AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(89);
                    c1576990r1y.getClass();
                    C1577000r1z.LIZ("livesdk_livevip_word_to_emoji_show", aFLambdaS356S0000000_4);
                    break;
                }
            }
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            C1581080r8Z c1581080r8Z = (C1581080r8Z) it4.next();
            c1581080r8Z.LJII = System.currentTimeMillis();
            c1581080r8Z.LJIIIIZZ = true;
        }
        if (this.g.getVisibility() != 0) {
            ManyAnimator.Controller controller = this.n;
            if (controller != null) {
                controller.LIZ();
            }
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 711);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS916S0100000_32, C1610470rty.LIZ());
            controllerLIZIZ.LIZ.start();
            this.n = controllerLIZIZ;
        }
    }
}
