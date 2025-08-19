package X;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMResourceOpt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCB extends FrameLayout implements InterfaceC1352570lC0, InterfaceC1846250y2G {
    public final DmtTextView a;
    public final DmtTextView b;
    public final ImageView c;
    public final ImageView d;
    public final ViewGroup e;
    public final ConstraintLayout f;
    public final DmtTextView g;
    public final AppCompatImageView h;
    public View i;

    @Override // X.InterfaceC1846250y2G
    public View getContentClickView() {
        return this.i;
    }

    private final void setShadow(View view) {
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                view.setOutlineSpotShadowColor(ResUtilKt.getColor(R.color.__res_0x7f0601a9));
            } else {
                view.setElevation(6.0f);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.v.sha115", "com_ss_android_ugc_aweme_im_sdk_share_view_ShareToastOptimizeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MCB(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1c7b, this, true);
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sdh);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0l2_res_0x7f0aad4a);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.notice_iv);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.single_avatar_iv);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.double_avatar_view);
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x1c);
        this.f = constraintLayout;
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v_6_res_0x7f0a91fc);
        this.h = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v_y);
        setShadow(constraintLayout);
    }

    public final void LIZLLL(List list) {
        UrlModel displayAvatar;
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                if (iMContact != null) {
                    displayAvatar = iMContact.getDisplayAvatar();
                } else {
                    displayAvatar = null;
                }
                if (displayAvatar != null) {
                    arrayList.add(displayAvatar);
                }
                if (arrayList.size() >= 2) {
                    break;
                }
            }
        }
        if (arrayList.size() == 0) {
            LJFF(null, true);
        } else if (arrayList.size() == 1) {
            LJ((UrlModel) arrayList.get(0), null);
        } else {
            LJ((UrlModel) arrayList.get(0), (UrlModel) arrayList.get(1));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01d6 A[Catch: all -> 0x0217, TryCatch #0 {all -> 0x0217, blocks: (B:28:0x0057, B:30:0x005b, B:31:0x005e, B:33:0x0064, B:35:0x0068, B:36:0x006b, B:38:0x006f, B:39:0x0073, B:41:0x0077, B:44:0x007e, B:46:0x0085, B:47:0x0088, B:49:0x008c, B:50:0x0090, B:52:0x0094, B:55:0x009b, B:57:0x00bb, B:58:0x00be, B:60:0x00c2, B:61:0x00c5, B:63:0x00cb, B:65:0x00cf, B:68:0x00d5, B:69:0x00dc, B:75:0x012a, B:77:0x0132, B:79:0x0136, B:80:0x0139, B:82:0x013d, B:83:0x0148, B:85:0x014c, B:86:0x0150, B:88:0x0154, B:91:0x015b, B:93:0x0162, B:94:0x0165, B:95:0x016e, B:121:0x01d6, B:123:0x01da, B:124:0x01dd, B:126:0x01e1, B:127:0x01e5, B:129:0x01e9, B:132:0x01f0, B:134:0x01f7, B:135:0x01fa, B:137:0x01fe, B:138:0x0209, B:98:0x0178, B:100:0x0180, B:102:0x0184, B:103:0x0189, B:105:0x018d, B:106:0x0191, B:108:0x0195, B:111:0x019c, B:113:0x01ae, B:114:0x01b1, B:116:0x01b5, B:117:0x01c3, B:118:0x01cc, B:70:0x00df, B:72:0x00f3, B:74:0x0101), top: B:146:0x0057 }] */
    @Override // X.InterfaceC1352570lC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MCB.LIZ(java.util.Map):void");
    }

    public final void LJFF(UrlModel urlModel, boolean z) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        LIZIZ(this.d, urlModel, z);
    }

    public final void LJ(UrlModel urlModel, UrlModel urlModel2) {
        ImageView imageView;
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.e;
        ImageView imageView3 = null;
        if (viewGroup2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.bd4);
        } else {
            imageView = null;
        }
        ViewGroup viewGroup3 = this.e;
        if (viewGroup3 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.bf3);
        }
        LIZIZ(imageView, urlModel, true);
        LIZIZ(imageView3, urlModel2, true);
    }

    public final void LIZJ(IMContact iMContact, boolean z) {
        UrlModel displayAvatar;
        IMConversation iMConversation;
        UrlModel displayAvatar2;
        if (iMContact != null) {
            displayAvatar = iMContact.getDisplayAvatar();
        } else {
            displayAvatar = null;
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (displayAvatar == null && (iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && iMConversation.isGroupChat()) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(((IMConversation) iMContact).getConversationId());
            if (conversationLJII != null) {
                List<Long> memberIds = conversationLJII.getMemberIds();
                ArrayList arrayList = new ArrayList();
                for (Long l : memberIds) {
                    C0FF8 c0ff8 = new C0FF8();
                    c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                    c0ff8.LIZ.LJ = "ShareToastOptimizeView-updateGroupLocalAvatar";
                    String string = l.toString();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZ = string;
                    IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                    if (iMUserLJJ != null) {
                        displayAvatar2 = iMUserLJJ.getDisplayAvatar();
                    } else {
                        displayAvatar2 = null;
                    }
                    if (displayAvatar2 != null) {
                        arrayList.add(displayAvatar2);
                    }
                    if (arrayList.size() >= 2) {
                        break;
                    }
                }
                if (arrayList.size() == 0) {
                    LJFF(null, true);
                    return;
                } else if (arrayList.size() == 1) {
                    LJ((UrlModel) arrayList.get(0), null);
                    return;
                } else {
                    LJ((UrlModel) arrayList.get(0), (UrlModel) arrayList.get(1));
                    return;
                }
            }
            LJFF(null, z);
            return;
        }
        LJFF(displayAvatar, z);
    }

    public final void LIZIZ(ImageView imageView, UrlModel urlModel, boolean z) {
        boolean z2;
        if (imageView == null) {
            return;
        }
        if (urlModel == null) {
            imageView.setImageResource(R.drawable.im_ic_img_signin_defaultavatar_dark);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
        c555440Ljf.LIZ("cause_ShareToastOptimizeView");
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_img_signin_defaultavatar_dark);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(z);
        c555440Ljf.LIZ.LJJ = builder.build();
        if (ABIMResourceOpt.LIZ() && C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c555440Ljf.LIZ.setUsePrivate(z2);
        ImFrescoHelper.LJJIJIIJI(c555440Ljf.LIZ);
    }
}
