package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10uK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19436910uK implements InterfaceC19438510ua, ByteXGenericLifecycleObserver {
    public final C19437210uN a;
    public RemoteImageSpanLoader b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        RemoteImageSpanLoader remoteImageSpanLoader = this.b;
        if (remoteImageSpanLoader != null) {
            remoteImageSpanLoader.LIZLLL = false;
        }
        this.b = null;
    }

    public C19436910uK(C19437210uN config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[PHI: r1
      0x005e: PHI (r1v5 java.lang.CharSequence) = (r1v2 java.lang.CharSequence), (r1v7 java.lang.CharSequence) binds: [B:22:0x005c, B:20:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC19438510ua
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C19437910uU r9) {
        /*
            r8 = this;
            java.lang.String r0 = "param"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.10uN r0 = r8.a
            androidx.lifecycle.LifecycleOwner r0 = r0.LIZIZ
            if (r0 == 0) goto L14
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto L14
            r0.addObserver(r8)
        L14:
            com.ss.android.ugc.aweme.profile.model.User r3 = r9.LIZ
            android.widget.TextView r7 = r9.LIZIZ
            if (r3 == 0) goto La4
            X.10uN r0 = r8.a
            java.lang.String r0 = r0.LIZ
            r5 = 0
            r4 = 1
            if (r0 == 0) goto La4
            int r0 = r0.length()
            if (r0 == 0) goto La4
            if (r7 == 0) goto La4
            r3.getUid()
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.ILightInteractionService r2 = r0.getInteractionService()
            X.10uN r0 = r8.a
            java.lang.String r1 = r0.LIZ
            if (r1 != 0) goto L3d
            java.lang.String r1 = "normal"
        L3d:
            java.lang.String r0 = r3.getSecUid()
            com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf r2 = r2.LJIIIIZZ(r1, r0)
            java.lang.String r6 = ""
            if (r2 == 0) goto L5b
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.ILightInteractionService r1 = r0.getInteractionService()
            int r0 = r7.getLineHeight()
            java.lang.CharSequence r1 = r1.LJIIIZ(r2, r0)
            if (r1 != 0) goto L5e
        L5b:
            r1 = r6
            if (r2 == 0) goto L65
        L5e:
            java.lang.String r0 = r2.LJ()
            if (r0 == 0) goto L65
            r6 = r0
        L65:
            int r0 = r6.length()
            if (r0 == 0) goto La1
            X.10uN r0 = r8.a
            int r0 = r0.LJ
            r3 = 2
            if (r0 == r3) goto La1
            com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader r0 = r8.b
            if (r0 == 0) goto L78
            r0.LIZLLL = r5
        L78:
            r0 = 0
            r8.b = r0
            com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader r2 = new com.ss.android.ugc.aweme.bizlogic.lightinteraction.RemoteImageSpanLoader
            r2.<init>(r7, r1, r6)
            X.10uN r1 = r8.a
            int r0 = r1.LIZJ
            r2.LJ = r0
            int r0 = r1.LIZLLL
            r2.LJFF = r0
            int r0 = r1.LJ
            if (r0 != r3) goto L9a
            r2.LJI = r4
            int r0 = r1.LJFF
            r2.LJII = r0
        L94:
            r8.b = r2
            r2.LIZIZ()
            return
        L9a:
            r2.LJI = r5
            int r0 = r1.LJFF
            r2.LJIIIIZZ = r0
            goto L94
        La1:
            r7.setText(r1)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19436910uK.LIZ(X.10uU):void");
    }
}
