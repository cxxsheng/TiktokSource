package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653650Pdg {
    public WeakReference<FragmentActivity> LIZIZ;
    public boolean LIZJ;
    public WeakReference<InterfaceC653810Pdw> LIZLLL;
    public final String[] LIZ = (String[]) C668970Q5s.LJJIII.getValue(null, C668970Q5s.LIZ[26]);
    public final C653820Pdx LJ = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Pdx
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDetached(FragmentManager fm, Fragment f) {
            InterfaceC653810Pdw interfaceC653810Pdw;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDetached(fm, f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("launch fragment detached:");
            sb.append(f.getClass().getName());
            ALogger.e("SoloKtvPermissionGuarantor", StringBuilderCache.release(sb));
            C653650Pdg c653650Pdg = this.a;
            if (c653650Pdg.LIZJ) {
                WeakReference<InterfaceC653810Pdw> weakReference = c653650Pdg.LIZLLL;
                if (weakReference != null && (interfaceC653810Pdw = weakReference.get()) != null) {
                    interfaceC653810Pdw.LIZ(false);
                }
                this.a.LIZJ = false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onFragmentAttached(androidx.fragment.app.FragmentManager r12, androidx.fragment.app.Fragment r13, android.content.Context r14) {
            /*
                r11 = this;
                java.lang.String r0 = "fm"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                java.lang.String r0 = "f"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                super.onFragmentAttached(r12, r13, r14)
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "launch fragment attached:"
                r1.append(r0)
                java.lang.Class r0 = r13.getClass()
                java.lang.String r0 = r0.getName()
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r3 = "SoloKtvPermissionGuarantor"
                com.bytedance.android.live.core.log.ALogger.e(r3, r0)
                X.0Pdg r2 = r11.a
                r2.getClass()
                java.lang.Class r0 = r13.getClass()
                java.lang.String r9 = r0.getName()
                java.lang.String r10 = r13.getTag()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "check target fragment:"
                r1.append(r0)
                r1.append(r9)
                java.lang.String r0 = ", config:"
                r1.append(r0)
                java.lang.String[] r0 = r2.LIZ
                java.lang.String r0 = java.util.Arrays.toString(r0)
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.bytedance.android.live.core.log.ALogger.i(r3, r0)
                java.lang.String[] r8 = r2.LIZ
                int r7 = r8.length
                r6 = 0
                r5 = 0
            L66:
                r4 = 1
                if (r5 >= r7) goto L8f
                r3 = r8[r5]
                boolean r0 = android.text.TextUtils.isEmpty(r9)
                r2 = 0
                r1 = 2
                if (r0 != 0) goto L90
                kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
                boolean r0 = kotlin.text.StringsKt.contains$default(r9, r3, r6, r1, r2)
                if (r0 == 0) goto L90
            L7c:
                X.0Pdg r0 = r11.a
                r0.LIZJ = r4
                java.lang.ref.WeakReference<X.0Pdw> r0 = r0.LIZLLL
                if (r0 == 0) goto L8f
                java.lang.Object r0 = r0.get()
                X.0Pdw r0 = (X.InterfaceC653810Pdw) r0
                if (r0 == 0) goto L8f
                r0.LIZ(r4)
            L8f:
                return
            L90:
                boolean r0 = android.text.TextUtils.isEmpty(r10)
                if (r0 != 0) goto L9f
                if (r10 == 0) goto L9f
                boolean r0 = kotlin.text.StringsKt.contains$default(r10, r3, r6, r1, r2)
                if (r0 != r4) goto L9f
                goto L7c
            L9f:
                int r5 = r5 + 1
                goto L66
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C653820Pdx.onFragmentAttached(androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment, android.content.Context):void");
        }
    };
}
