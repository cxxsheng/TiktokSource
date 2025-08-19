package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.IDetailTailService;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.views.MentionTextView;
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

/* renamed from: X.0e3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078050e3E extends RecyclerView.ViewHolder {
    public final Fragment a;
    public AvatarImageWithVerify b;
    public View c;
    public DmtTextView d;
    public MentionTextView e;
    public final int f;
    public float g;
    public DmtTextView h;
    public FrameLayout i;
    public RemoteImageView j;
    public Comment k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2923m;
    public final C1078040e3D n;
    public final InterfaceC1078110e3K o;

    public final List h2(Comment comment, String str) {
        int iLastIndexOf$default;
        Context context;
        Emoji emoji;
        List<CommentImageStruct> imageList;
        ArrayList arrayList = new ArrayList();
        String strLJFF = C1042140d7J.LJFF(comment);
        if (strLJFF != null) {
            if (str != null) {
                iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, strLJFF, 0, false, 6, (Object) null);
            } else {
                iLastIndexOf$default = 0;
            }
            int length = iLastIndexOf$default + strLJFF.length();
            IDetailTailService iDetailTailServiceLIZJ = DetailTailServiceImpl.LIZJ();
            MentionTextView mentionTextView = this.e;
            if (mentionTextView != null) {
                context = mentionTextView.getContext();
            } else {
                context = null;
            }
            if (comment != null) {
                emoji = comment.getEmoji();
                imageList = comment.getImageList();
            } else {
                emoji = null;
                imageList = null;
            }
            arrayList.addAll(iDetailTailServiceLIZJ.LIZIZ(new C1071060drx(context, emoji, (List) imageList, C1044620dBJ.LJJJJIZL(comment), C1044620dBJ.LJJI(comment), iLastIndexOf$default, length, "message", CommentColorMode.MODE_LIGHT_OR_DARK, (C1071070dry) null, false, (Function0) null, 7680)));
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1078050e3E(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.f = 12;
        this.f2923m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS835S0100000_4(this, 593));
        this.n = new C1078040e3D();
        InterfaceC1078110e3K interfaceC1078110e3KLJJIJIIJI = SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();
        this.o = interfaceC1078110e3KLJJIJIIJI;
        this.b = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sds);
        this.e = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sdw);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2jt_res_0x7f0ab995);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sd6);
        this.j = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sev);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.seb);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sef);
        DmtTextView dmtTextView = this.d;
        ViewGroup.LayoutParams layoutParams = null;
        if (dmtTextView != null) {
            dmtTextView.setTypeface(null, 1);
        }
        this.g = UIUtils.getScreenWidth(this.itemView.getContext()) - MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(this.itemView.getContext(), 182.0f));
        C1362860lSb.LIZJ(this.d);
        C1362860lSb.LIZJ(this.b);
        C1362860lSb.LIZJ(this.j);
        View view = this.l;
        if (view != null) {
            interfaceC1078110e3KLJJIJIIJI.LIZJ(view);
        }
        AvatarImageWithVerify avatarImageWithVerify = this.b;
        if (avatarImageWithVerify != null && (layoutParams = avatarImageWithVerify.getLayoutParams()) != null) {
            layoutParams.width = UnitUtils.dp2px(56.0d);
            layoutParams.height = UnitUtils.dp2px(56.0d);
        }
        AvatarImageWithVerify avatarImageWithVerify2 = this.b;
        if (avatarImageWithVerify2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageWithVerify2, layoutParams);
        }
        DmtTextView dmtTextView2 = this.h;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.__res_0x7f060103));
            dmtTextView2.setBackground(ContextCompat.getDrawable(dmtTextView2.getContext(), R.drawable.__res_0x7f08097d));
        }
        if (C205139158s.LIZIZ.LIZIZ().LIZJ()) {
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            InterfaceC1383690m0C interfaceC1383690m0CLIZIZ = c19452010wl.LIZIZ();
            AvatarImageWithVerify avatarImageWithVerify3 = this.b;
            LargeFontRule largeFontRule = LargeFontRule.MAX_130;
            interfaceC1383690m0CLIZIZ.LIZLLL(avatarImageWithVerify3, 56, 56, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(this.c, 64, 64, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.d, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(this.h, -1, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.h, 10, largeFontRule);
            c19452010wl.LIZIZ().LIZIZ(this.e, 15, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(this.i, -1, 64, largeFontRule);
            c19452010wl.LIZIZ().LIZLLL(this.j, 64, 64, largeFontRule);
        }
    }
}
