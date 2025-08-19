package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.activity.result.ActivityResultLauncher;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.SettingsQuickAlbumBehaviorTrack;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Ls9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560700Ls9 extends MediaChooseViewHolder2 {
    public static final /* synthetic */ int v = 0;
    public final String p;
    public final ActivityResultLauncher<Intent> q;
    public DmtTextView r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f1659t;
    public int u;

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final boolean q2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void s2(View view) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2, X.C574150MXa
    public final void k2() {
        super.k2();
        Object objH2 = h2(R.id.yxz);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        this.r = (DmtTextView) objH2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2, X.C574150MXa
    public final void j2() {
        RemoteImageView remoteImageViewO2 = o2();
        if (remoteImageViewO2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageViewO2, new ACListenerS40S0100000_2(this, 2380));
        }
        this.j = new InterfaceC560750LsE() { // from class: X.0LsA
            @Override // X.InterfaceC560750LsE
            public final void LIZ(Cursor cursor, int i, MediaModel data) {
                Activity activityLJ;
                Intrinsics.checkNotNullParameter(data, "data");
                if (this.LIZ.m2()) {
                    Context context = this.LIZ.itemView.getContext();
                    if (!(context instanceof Activity) || (activityLJ = (Activity) context) == null) {
                        activityLJ = C1740710vI2.LJ();
                    }
                    if (activityLJ != null) {
                        AhaUtil.Companion.getClass();
                        Hardware.LIZ.vibrate().getClass();
                        C559490LqC.LIZIZ(25L);
                        String str = this.LIZ.p;
                        LinkScene linkScene = LinkScene.UPLOAD;
                        C1744080vNT.LIZ(this, str, linkScene);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZ.p);
                        sb.append("_choose");
                        C1744080vNT.LJIIJ(this, StringBuilderCache.release(sb), linkScene);
                        C560700Ls9 c560700Ls9 = this.LIZ;
                        C0M7I.LIZLLL(activityLJ, c560700Ls9.a, c560700Ls9.i, cursor, "long_press", c560700Ls9.p, c560700Ls9.q, c560700Ls9.o2());
                        return;
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.MEDIA_CHOOSE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("can't get activity, it.context = ");
                    sb2.append(this.LIZ.itemView.getContext().getClass());
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                }
            }
        };
        RemoteImageView remoteImageViewO22 = o2();
        if (remoteImageViewO22 != null) {
            remoteImageViewO22.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0LsK
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    int width = view.getWidth();
                    int height = view.getHeight();
                    this.LIZ.getClass();
                    outline.setRoundRect(0, 0, width, height, UnitUtils.dp2px(6.0d));
                }
            });
        }
        RemoteImageView remoteImageViewO23 = o2();
        if (remoteImageViewO23 != null) {
            remoteImageViewO23.setClipToOutline(true);
        }
    }

    public final String w2(long j) {
        if (j > 9) {
            return String.valueOf(j);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('0');
        sb.append(j);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void r2(boolean z) {
        int size;
        String str;
        if (((Boolean) SettingsQuickAlbumBehaviorTrack.LIZ.getValue()).booleanValue()) {
            int adapterPosition = getAdapterPosition();
            List<MediaModel> value = this.a.ul1().getValue();
            if (value != null) {
                size = value.size();
            } else {
                size = 0;
            }
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (z) {
                str = "select";
            } else {
                str = "unselect";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("action_type", str);
            c1849320y7D.LJIL(adapterPosition, "index");
            c1849320y7D.LJIL(size, "select_count");
            C1866710yZG.LJFF("quick_album_action", c1849320y7D.builder());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void u2(MediaModel mediaModel, boolean z) {
        int i;
        boolean zIsVideo;
        String strRelease;
        int i2;
        Context context = this.itemView.getContext();
        if (z) {
            i = R.string.__res_0x7f114930;
        } else {
            i = R.string.__res_0x7f11455e;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (mediaModel != null) {
            zIsVideo = mediaModel.isVideo();
        } else {
            zIsVideo = false;
        }
        if (zIsVideo) {
            StringBuilder sb = StringBuilderCache.get();
            DmtTextView dmtTextView = this.r;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                dmtTextView = null;
            }
            sb.append((Object) dmtTextView.getText());
            sb.append(", ");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        Context context2 = this.itemView.getContext();
        if (mediaModel != null && mediaModel.isVideo()) {
            i2 = R.string.__res_0x7f113b2f;
        } else {
            i2 = R.string.__res_0x7f1142fe;
        }
        String string2 = context2.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.itemView.getContext().getString(R.string.__res_0x7f113a90);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        RemoteImageView remoteImageViewO2 = o2();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(string2);
        sb2.append(string);
        sb2.append(", ");
        sb2.append(string3);
        C1435805cv.LIZIZ(remoteImageViewO2, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C560700Ls9(View itemView, MediaChooseViewModel2 viewModel, String conversationId, ActivityResultLauncher<Intent> launcher) {
        super(itemView, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.p = conversationId;
        this.q = launcher;
        this.s = UExKt.LIZIZ(32);
        this.f1659t = UExKt.LIZIZ(20);
        this.u = -1;
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2
    public final void l2(MediaModel data, int i, int i2, Cursor cursor, int i3) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isImage() || data.isGif() || data.isVideo()) {
            this.u = i;
            super.l2(data, i, i2, cursor, i3);
            RemoteImageView remoteImageViewO2 = o2();
            if (remoteImageViewO2 != null) {
                C560640Ls3 c560640Ls3 = new C560640Ls3(i3, this.a.f.getStartClickTime(), this.a.i, this.a.f.getScene(), "im_fast_album", "QuickChooseImageViewHolder");
                if (ImAlbumRefactorExp.LIZ()) {
                    MediaHelper.INSTANCE.getClass();
                    MediaHelper.LIZIZ(remoteImageViewO2, data, i, i2, c560640Ls3);
                } else {
                    MediaHelper.LIZJ(MediaHelper.INSTANCE, remoteImageViewO2, data, i, i2, c560640Ls3);
                }
                this.a.i = false;
            }
            if (data.isVideo()) {
                if (data.getDuration() < 0) {
                    DmtTextView dmtTextView = this.r;
                    if (dmtTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                        dmtTextView = null;
                    }
                    C1707880uR5.LIZLLL(dmtTextView);
                } else {
                    DmtTextView dmtTextView2 = this.r;
                    if (dmtTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                        dmtTextView2 = null;
                    }
                    C1707880uR5.LJFF(dmtTextView2);
                    DmtTextView dmtTextView3 = this.r;
                    if (dmtTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                        dmtTextView3 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = dmtTextView3.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = this.u;
                        layoutParams2.height = this.s;
                        DmtTextView dmtTextView4 = this.r;
                        if (dmtTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                            dmtTextView4 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView4, layoutParams2);
                    }
                    long duration = data.getDuration() / 1000;
                    long j = 3600;
                    long j2 = duration / j;
                    long j3 = duration - (j * j2);
                    long j4 = 60;
                    long j5 = j3 / j4;
                    long j6 = j3 - (j4 * j5);
                    if (j6 <= 0) {
                        j6 = 1;
                    }
                    String strRelease = "";
                    if (j2 > 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(w2(j2));
                        sb.append(':');
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(w2(j5));
                    sb2.append(':');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(w2(j6));
                    String strRelease3 = StringBuilderCache.release(sb3);
                    DmtTextView dmtTextView5 = this.r;
                    if (dmtTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                        dmtTextView5 = null;
                    }
                    dmtTextView5.setText(strRelease3);
                }
            } else if (data.isGif()) {
                DmtTextView dmtTextView6 = this.r;
                if (dmtTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                    dmtTextView6 = null;
                }
                dmtTextView6.setText(C0FEA.LIZ(R.string.__res_0x7f114286));
                DmtTextView dmtTextView7 = this.r;
                if (dmtTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                    dmtTextView7 = null;
                }
                C1707880uR5.LJFF(dmtTextView7);
                DmtTextView dmtTextView8 = this.r;
                if (dmtTextView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                    dmtTextView8 = null;
                }
                ViewGroup.LayoutParams layoutParams3 = dmtTextView8.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.width = this.u;
                    layoutParams3.height = this.s;
                    DmtTextView dmtTextView9 = this.r;
                    if (dmtTextView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                        dmtTextView9 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView9, layoutParams3);
                }
            } else {
                DmtTextView dmtTextView10 = this.r;
                if (dmtTextView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
                    dmtTextView10 = null;
                }
                C1707880uR5.LIZLLL(dmtTextView10);
            }
            View view = this.e;
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                int i4 = this.f1659t;
                layoutParams.width = i4;
                layoutParams.height = i4;
                View view2 = this.e;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                }
            }
            u2(data, this.a.wl1(data));
        }
    }
}
