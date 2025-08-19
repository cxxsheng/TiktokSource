package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.IListTag;
import com.bytedance.android.live.liveinteract.plantform.model.IListTagEcomViewContent;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295900Bc1 implements InterfaceC295990BcA<C296040BcF, IBaseUser> {
    public static WeakReference<IBaseUser> LIZIZ;
    public static WeakReference<List<IListTag>> LIZJ;
    public static final C295900Bc1 LIZ = new C295900Bc1();
    public static String LIZLLL = "";
    public static final C296040BcF LJ = C296040BcF.LIZ;

    @Override // X.InterfaceC295990BcA
    public final AbstractC296050BcG LIZIZ() {
        return LJ;
    }

    @Override // X.InterfaceC295990BcA
    public final String LIZLLL() {
        return LIZLLL;
    }

    public final boolean LJ() {
        Long lValueOf;
        List<IListTag> list;
        Object next;
        IListTagEcomViewContent ecomViewTag;
        WeakReference<IBaseUser> weakReference = LIZIZ;
        IImageModel ecomViewTag2 = null;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        IBaseUser iBaseUser = weakReference.get();
        if (iBaseUser == null) {
            return false;
        }
        IFollowInfo followInfo = iBaseUser.getFollowInfo();
        if (followInfo != null) {
            lValueOf = Long.valueOf(followInfo.getFollowStatus());
        } else {
            lValueOf = null;
        }
        WeakReference<List<IListTag>> weakReference2 = LIZJ;
        if (weakReference2 != null && (list = weakReference2.get()) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IListTag) next).getType() == 4) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IListTag iListTag = (IListTag) next;
            if (iListTag != null && (ecomViewTag = iListTag.getEcomViewTag()) != null) {
                ecomViewTag2 = ecomViewTag.getEcomViewTag();
            }
        }
        if ((lValueOf == null || (lValueOf.longValue() != 2 && lValueOf.longValue() != 3)) && (ecomViewTag2 == null || !ecomViewTag2.isValid())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3800, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec  */
    @Override // X.InterfaceC295990BcA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r13, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r14) {
        /*
            r12 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.ref.WeakReference<com.bytedance.android.live.base.model.user.IBaseUser> r0 = X.C295900Bc1.LIZIZ
            r10 = 0
            if (r0 != 0) goto L10
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r10
        L10:
            java.lang.Object r0 = r0.get()
            com.bytedance.android.live.base.model.user.IBaseUser r0 = (com.bytedance.android.live.base.model.user.IBaseUser) r0
            if (r0 != 0) goto L19
            return
        L19:
            com.bytedance.android.live.api.IFollowInfo r0 = r0.getFollowInfo()
            if (r0 == 0) goto Lef
            long r0 = r0.getFollowStatus()
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
        L27:
            java.lang.ref.WeakReference<java.util.List<com.bytedance.android.live.liveinteract.plantform.model.IListTag>> r0 = X.C295900Bc1.LIZJ
            r9 = 1
            r3 = 0
            if (r0 == 0) goto Lec
            java.lang.Object r0 = r0.get()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lec
            java.util.Iterator r4 = r0.iterator()
        L39:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Le9
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.IListTag r0 = (com.bytedance.android.live.liveinteract.plantform.model.IListTag) r0
            int r1 = r0.getType()
            r0 = 4
            if (r1 != r0) goto L39
        L4d:
            com.bytedance.android.live.liveinteract.plantform.model.IListTag r2 = (com.bytedance.android.live.liveinteract.plantform.model.IListTag) r2
            if (r2 == 0) goto Lec
            com.bytedance.android.live.liveinteract.plantform.model.IListTagEcomViewContent r0 = r2.getEcomViewTag()
            if (r0 == 0) goto Lec
            com.bytedance.android.live.api.IImageModel r8 = r0.getEcomViewTag()
        L5b:
            r0 = 2131408942(0x7f0ab82e, float:1.8438978E38)
            android.view.View r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r13, r0)
            android.widget.TextView r7 = (android.widget.TextView) r7
            r0 = 2131379957(0x7f0a46f5, float:1.838019E38)
            android.view.View r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r13, r0)
            com.bytedance.android.live.core.widget.HSImageView r6 = (com.bytedance.android.live.core.widget.HSImageView) r6
            r0 = 2131108776(0x7f0623a8, float:1.7830169E38)
            int r0 = X.C1621630sBy.LJ(r0)
            r7.setTextColor(r0)
            r2 = 1086324736(0x40c00000, float:6.0)
            float r0 = X.C1621630sBy.LIZIZ(r2)
            int r1 = (int) r0
            float r0 = X.C1621630sBy.LIZIZ(r2)
            int r0 = (int) r0
            r7.setPadding(r1, r3, r0, r3)
            r5 = 2131255454(0x7f08609e, float:1.8127667E38)
            if (r11 == 0) goto Lcb
            long r3 = r11.longValue()
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto La9
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r7)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJJ(r6)
            r13.setBackgroundResource(r5)
            r0 = 2131866058(0x7f11b1ca, float:1.936612E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r7.setText(r0)
        La8:
            return
        La9:
            long r3 = r11.longValue()
            r1 = 3
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lcb
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r7)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJJ(r6)
            r13.setBackgroundResource(r5)
            r0 = 2131866056(0x7f11b1c8, float:1.9366115E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r7.setText(r0)
            java.lang.String r0 = "fan_label"
            X.C295900Bc1.LIZLLL = r0
            return
        Lcb:
            if (r8 == 0) goto La8
            boolean r0 = r8.isValid()
            if (r0 != r9) goto La8
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r6)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJJ(r7)
            r13.setBackground(r10)
            X.0BcC r0 = new X.0BcC
            r0.<init>()
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIILIIL(r6, r8, r0)
            java.lang.String r0 = "frequently_browse"
            X.C295900Bc1.LIZLLL = r0
            return
        Le9:
            r2 = r10
            goto L4d
        Lec:
            r8 = r10
            goto L5b
        Lef:
            r11 = r10
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C295900Bc1.LIZJ(android.view.View, kotlin.jvm.functions.Function1):void");
    }
}
