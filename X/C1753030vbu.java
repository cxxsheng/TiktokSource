package X;

import Y.AConsumerS121S0100000_34;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753030vbu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, long j, final String barId) {
        Intrinsics.checkNotNullParameter(barId, "barId");
        CommonNetApiUtil.LIZ.updateFloatingBar(j, barId, i).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickHelper$notifyServer$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyServer success, barId: ");
                sb.append(barId);
                sb.append(", opt=");
                sb.append(i);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        }, 43), new AConsumerS121S0100000_34(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.foundation.chatsticktopbar.ChatStickHelper$notifyServer$disposable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyServer error,e: ");
                sb.append(th);
                sb.append(", barId: ");
                sb.append(barId);
                sb.append(", opt=");
                sb.append(i);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 43));
    }
}
