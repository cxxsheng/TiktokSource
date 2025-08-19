package X;

import Y.ACallableS108S0200000_10;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.experiment.ApplinkCutDeeplinkActivityExp;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0ifz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255840ifz extends AbstractC1256600ihD {
    public C1255840ifz(Context context) {
        super(context);
    }

    @Override // X.AbstractC1256600ihD
    public final Uri LIZ(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk1128");
        sb.append("://");
        sb.append("shortlink");
        String strRelease = StringBuilderCache.release(sb);
        LIZIZ(uri, new InterfaceC1255830ify() { // from class: X.0ifv
            @Override // X.InterfaceC1255830ify
            public final void LIZ(Context context, Intent intent) {
                if (ActivityStack.getValidTopActivity() != null && ApplinkCutDeeplinkActivityExp.LIZ()) {
                    DeepLinkServiceImpl.LIZ().deeplink((Activity) context, intent, DeepLinkEnv$FromScene.APP_LINK);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            }
        });
        return Uri.parse(strRelease);
    }

    public final void LIZIZ(final Uri uri, final InterfaceC1255830ify interfaceC1255830ify) {
        if (uri == null) {
            return;
        }
        Task.callInBackground(new ACallableS108S0200000_10(this, uri, 5)).onSuccess(new Continuation() { // from class: X.0ihC
            /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[PHI: r3 r4
              0x0042: PHI (r3v4 android.content.Intent) = (r3v3 android.content.Intent), (r3v5 android.content.Intent) binds: [B:30:0x00a8, B:12:0x0040] A[DONT_GENERATE, DONT_INLINE]
              0x0042: PHI (r4v2 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:30:0x00a8, B:12:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task r14) {
                /*
                    Method dump skipped, instructions count: 319
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1256590ihC.then(bolts.Task):java.lang.Object");
            }
        });
    }
}
