package X;

import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.IDetailTailService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentMergeNegativeImageSpanSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.notice.merge.CommentMergeViewModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.views.MentionTextView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0e3B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnLongClickListenerC1078020e3B extends RecyclerView.ViewHolder implements View.OnLongClickListener {
    public boolean A;
    public int B;
    public final AObjectS80S0200000_24 C;
    public final C1078040e3D D;
    public final Lazy E;
    public final InterfaceC1078110e3K F;
    public Drawable G;
    public final Fragment a;
    public final AvatarImageWithVerify b;
    public final View c;
    public final DmtTextView d;
    public final MentionTextView e;
    public final int f;
    public final float g;
    public final DmtTextView h;
    public final FrameLayout i;
    public final RemoteImageView j;
    public Comment k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final MentionTextView f2921m;
    public final MentionTextView n;
    public final ImageView o;
    public final ImageView p;
    public final DmtTextView q;
    public final LinearLayout r;
    public final ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f2922t;
    public final LinearLayout u;
    public final ImageView v;
    public final DmtTextView w;
    public final LinearLayout x;
    public InterfaceC1078180e3R y;
    public boolean z;

    public final CommentMergeViewModel k2() {
        return (CommentMergeViewModel) this.E.getValue();
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return h2(this, view);
        }
        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1078020e3B.class.getName());
        return h2(this, view);
    }

    public final Drawable j2(int i, Context context) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        this.G = drawable;
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            if (drawableMutate != null) {
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            }
        }
        return this.G;
    }

    public static boolean h2(ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B, View v) {
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(viewOnLongClickListenerC1078020e3B.toString());
                sb.append(',');
                if (v == null) {
                    simpleName = null;
                } else {
                    simpleName = v.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not.me.CommentMergeNegativeHolder", "com_ss_android_ugc_aweme_notice_merge_CommentMergeNegativeHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        viewOnLongClickListenerC1078020e3B.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int layoutPosition = viewOnLongClickListenerC1078020e3B.getLayoutPosition();
        InterfaceC1078180e3R interfaceC1078180e3R = viewOnLongClickListenerC1078020e3B.y;
        if (interfaceC1078180e3R != null && layoutPosition > -1) {
            interfaceC1078180e3R.Y2(layoutPosition - viewOnLongClickListenerC1078020e3B.k2().f);
        }
        if (Boolean.TRUE != null) {
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnLongClickListenerC1078020e3B(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.f = 12;
        this.B = -1;
        this.C = new AObjectS80S0200000_24(this, itemView, 12);
        this.D = new C1078040e3D();
        this.E = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 595));
        InterfaceC1078110e3K interfaceC1078110e3KLJJIJIIJI = SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();
        this.F = interfaceC1078110e3KLJJIJIIJI;
        AvatarImageWithVerify avatarImageWithVerify = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.b = avatarImageWithVerify;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sds);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MentionTextView mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sdw);
        this.e = mentionTextView;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2jt_res_0x7f0ab995);
        this.h = dmtTextView;
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sd6);
        this.i = frameLayout;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sev);
        this.j = remoteImageView;
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.seb);
        this.d = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sef);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0i2_res_0x7f0aacd2);
        MentionTextView mentionTextView2 = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sd0);
        this.f2921m = mentionTextView2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f9r);
        this.o = imageView;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cs6);
        this.p = imageView2;
        DmtTextView dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cs7);
        this.q = dmtTextView3;
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cs3);
        this.r = linearLayout;
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fl3);
        this.s = imageView3;
        DmtTextView dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fvg);
        this.f2922t = dmtTextView4;
        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fu3);
        this.u = linearLayout2;
        ImageView imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b08);
        this.v = imageView4;
        DmtTextView dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b1c);
        this.w = dmtTextView5;
        LinearLayout linearLayout3 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b06);
        this.x = linearLayout3;
        MentionTextView mentionTextView3 = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sdx);
        this.n = mentionTextView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, this);
        if (dmtTextView2 != null) {
            dmtTextView2 = dmtTextView2;
            dmtTextView2.setTypeface(null, 1);
        }
        this.g = UIUtils.getScreenWidth(itemView.getContext()) - MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(itemView.getContext(), 182.0f));
        C1362860lSb.LIZJ(dmtTextView2);
        C1362860lSb.LIZJ(avatarImageWithVerify);
        C1362860lSb.LIZJ(remoteImageView);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            interfaceC1078110e3KLJJIJIIJI.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (avatarImageWithVerify != null) {
            ViewGroup.LayoutParams layoutParams = avatarImageWithVerify.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = UnitUtils.dp2px(56.0d);
                layoutParams.height = UnitUtils.dp2px(56.0d);
            }
            if (avatarImageWithVerify != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageWithVerify, layoutParams);
            }
        }
        if (C205139158s.LIZIZ.LIZIZ().LIZJ()) {
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
            LargeFontRule largeFontRule = LargeFontRule.MAX_130;
            interfaceC1383690m0CLIZIZ.LIZLLL(avatarImageWithVerify, 56, 56, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 64, 64, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(dmtTextView2, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(dmtTextView, -1, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(dmtTextView, 10, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, -1, 24, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(imageView, 16, 16, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(mentionTextView2, 12, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(mentionTextView, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(mentionTextView3, 13, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(frameLayout, -1, 64, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(remoteImageView, 64, 64, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(linearLayout, -1, 24, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(imageView2, 16, 16, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(dmtTextView3, 12, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(linearLayout2, -1, 24, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(imageView3, 16, 16, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(dmtTextView4, 12, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(linearLayout3, -1, 24, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(imageView4, 16, 16, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(dmtTextView5, 12, largeFontRule);
        }
    }

    public final List<TextExtraStruct> i2(String str, Comment comment, Boolean bool) {
        int iLastIndexOf$default;
        Context context;
        Emoji emoji;
        List<CommentImageStruct> imageList;
        ArrayList arrayList = new ArrayList();
        String strLJFF = C1042140d7J.LJFF(comment);
        if (strLJFF != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                strLJFF = "";
            }
            if (str != null) {
                iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, strLJFF, 0, false, 6, (Object) null);
            } else {
                iLastIndexOf$default = 0;
            }
            int length = strLJFF.length() + iLastIndexOf$default;
            List<CommentImageStruct> imageList2 = null;
            if (((Boolean) CommentMergeNegativeImageSpanSettings.LIZ.getValue()).booleanValue() && iLastIndexOf$default == -1 && comment != null && (imageList = comment.getImageList()) != null && !imageList.isEmpty()) {
                length = 1;
            }
            IDetailTailService iDetailTailServiceLIZJ = DetailTailServiceImpl.LIZJ();
            MentionTextView mentionTextView = this.e;
            if (mentionTextView != null) {
                context = mentionTextView.getContext();
            } else {
                context = null;
            }
            if (comment != null) {
                emoji = comment.getEmoji();
                imageList2 = comment.getImageList();
            } else {
                emoji = null;
            }
            arrayList.addAll(iDetailTailServiceLIZJ.LIZIZ(new C1071060drx(context, emoji, (List) imageList2, C1044620dBJ.LJJJJIZL(comment), C1044620dBJ.LJJI(comment), iLastIndexOf$default, length, "message", CommentColorMode.MODE_LIGHT_OR_DARK, (C1071070dry) null, true, (Function0) null, 6656)));
        }
        return arrayList;
    }
}
