package X;

import Y.AConsumerS124S0100000_37;
import Y.AOSubscribeS89S1100000_27;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS28S2200000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895240zJH {
    public static void LIZIZ(String str, IInteractEmojiAnim iInteractEmojiAnim) {
        List<IImageModel> resources;
        if (iInteractEmojiAnim == null || (resources = iInteractEmojiAnim.getResources()) == null || resources.size() == 0) {
            return;
        }
        for (IImageModel iImageModel : resources) {
            Intrinsics.checkNotNullExpressionValue(iImageModel.getUrls(), "<get-urls>(...)");
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(str);
            sb.append(iImageModel.getUri());
            arrayList.add(StringBuilderCache.release(sb));
            iImageModel.setUrls(arrayList);
        }
        if (iInteractEmojiAnim.getSoundUrl() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("file://");
            sb2.append(str);
            sb2.append(iInteractEmojiAnim.getSoundUrl());
            iInteractEmojiAnim.setSoundUrl(StringBuilderCache.release(sb2));
        }
    }

    public final void LIZ(String path, CompositeDisposable dis, final Function2 onResult) {
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(dis, "dis");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append("extra.json");
        final String key = StringBuilderCache.release(sb);
        C651402Zh<String, ITalkRoomInteractEmoji> c651402Zh = C1895250zJI.LIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(key) && (iTalkRoomInteractEmoji = C1895250zJI.LIZ.get(key)) != null) {
            ITalkRoomInteractEmoji iTalkRoomInteractEmoji2 = (ITalkRoomInteractEmoji) C21248617yr.LIZLLL(ITalkRoomInteractEmoji.class);
            iTalkRoomInteractEmoji2.setReceiverEmoji(iTalkRoomInteractEmoji.getReceiverEmoji());
            iTalkRoomInteractEmoji2.setSenderEmoji(iTalkRoomInteractEmoji.getSenderEmoji());
            iTalkRoomInteractEmoji2.setPathEmoji(iTalkRoomInteractEmoji.getPathEmoji());
            onResult.invoke(Boolean.TRUE, iTalkRoomInteractEmoji2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("readAndParseInteractEmoji#hit cache key:");
            sb2.append(key);
            ALogger.i("InteractAnimation.ResourceReader", StringBuilderCache.release(sb2));
            return;
        }
        dis.add(Observable.create(new AOSubscribeS89S1100000_27(this, key, 0)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS28S2200000_37(onResult, (Function2<? super Boolean, ? super ITalkRoomInteractEmoji, Unit>) key, (String) this, (C1895240zJH) path, (String) 1), 7), new AConsumerS124S0100000_37((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.animation.data.InteractResourceReader$readAndParseInteractEmoji$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                onResult.invoke(Boolean.FALSE, null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("readAndParseInteractEmoji#error:");
                sb3.append(key);
                sb3.append(", ");
                sb3.append(th);
                ALogger.i("InteractAnimation.ResourceReader", StringBuilderCache.release(sb3));
                return Unit.INSTANCE;
            }
        }, 7)));
    }
}
