package X;

import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328960CoF {
    public static final C328960CoF LIZ = new C328960CoF();
    public static C0DVZ LIZIZ;
    public static SceneInfo LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0DVZ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r5, java.util.List r6, androidx.fragment.app.FragmentActivity r7, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r8) {
        /*
            java.lang.String r0 = "anchorV4VM"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r4 = 0
            if (r6 == 0) goto La4
            java.util.Iterator r2 = r6.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.C0CWW
            if (r0 == 0) goto L16
        L24:
            com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem r1 = (com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem) r1
        L26:
            boolean r0 = r1 instanceof X.C0CWW
            if (r0 == 0) goto La0
            X.0CWW r1 = (X.C0CWW) r1
        L2c:
            com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO r0 = r5.Tl1(r1)
            if (r0 == 0) goto L9e
            long r0 = r0.getAuctionStatus()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        L3a:
            com.bytedance.android.shopping.anchorv4.dto.Control r0 = r8.v
            if (r0 == 0) goto L9c
            boolean r0 = r0.getLongConnectionEnabled()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L46:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L99
            if (r3 == 0) goto L99
            long r5 = r3.longValue()
            r1 = 2
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto L64
            long r5 = r3.longValue()
            r1 = 1
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L99
        L64:
            X.0DVZ r3 = new X.0DVZ
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r7)
            com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta r0 = r8.bl1()
            if (r0 == 0) goto L9a
            boolean r1 = r0.getFromLive()
            r0 = 1
            if (r1 != r0) goto L9a
        L78:
            r3.<init>(r2, r0)
            X.C328960CoF.LIZIZ = r3
            com.bytedance.android.ec.core.frontier.SceneInfo r2 = new com.bytedance.android.ec.core.frontier.SceneInfo
            com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta r0 = r8.bl1()
            if (r0 == 0) goto L89
            java.lang.String r4 = r0.getProductId()
        L89:
            java.lang.String r0 = "EcomGoodsDetail"
            r2.<init>(r0, r4)
            X.C328960CoF.LIZJ = r2
            X.0DVZ r1 = X.C328960CoF.LIZIZ
            if (r1 == 0) goto L99
            com.bytedance.android.ec.core.frontier.WsConnectionManager r0 = com.bytedance.android.ec.core.frontier.WsConnectionManager.INSTANCE
            r0.register(r2, r1)
        L99:
            return
        L9a:
            r0 = 0
            goto L78
        L9c:
            r1 = r4
            goto L46
        L9e:
            r3 = r4
            goto L3a
        La0:
            r1 = r4
            goto L2c
        La2:
            r1 = r4
            goto L24
        La4:
            r1 = r4
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C328960CoF.LIZIZ(com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM, java.util.List, androidx.fragment.app.FragmentActivity, com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM):void");
    }

    @JvmStatic
    public static final void LIZ(AnchorV4VM anchorV4VM, List<? extends ISlcAdapterItem> list, boolean z, C328710Cnq c328710Cnq, Function0<Unit> function0, Function0<Unit> displayToast) {
        Long l;
        ISlcAdapterItem iSlcAdapterItem;
        C0CWW c0cww;
        Object next;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(displayToast, "displayToast");
        if (c328710Cnq != null && (l = c328710Cnq.LIZ) != null && l.longValue() == 2) {
            Long lValueOf = null;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C0CWW) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                iSlcAdapterItem = (ISlcAdapterItem) next;
            } else {
                iSlcAdapterItem = null;
            }
            if (iSlcAdapterItem instanceof C0CWW) {
                c0cww = (C0CWW) iSlcAdapterItem;
            } else {
                c0cww = null;
            }
            ActivityVO activityVOTl1 = anchorV4VM.Tl1(c0cww);
            if (activityVOTl1 != null) {
                lValueOf = Long.valueOf(activityVOTl1.getAuctionStatus());
            }
            if (z) {
                if (lValueOf != null) {
                    if (lValueOf.longValue() == 4 || lValueOf.longValue() == 7) {
                        displayToast.invoke();
                        return;
                    }
                    return;
                }
                return;
            }
            if (lValueOf == null) {
                return;
            }
            if ((lValueOf.longValue() != 3 && lValueOf.longValue() != 4 && lValueOf.longValue() != 7) || function0 == null) {
                return;
            }
            function0.invoke();
        }
    }
}
