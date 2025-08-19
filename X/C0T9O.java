package X;

import Y.ACListenerS55S0100000_18;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.settings.SyncVideoViewDescSettings;
import com.ss.android.ugc.aweme.settings.SyncVideoViewDescStruct;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.MidVideoPlanStatus;
import com.ss.android.ugc.aweme.shortvideo.MidVideoSyncPermissionStruct;
import com.ss.android.ugc.aweme.shortvideo.VideoLandscapeStatus;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncSwitchType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishVideoSyncXiguaTextExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoSyncPanel;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.BeautyMeImagesSyncMob;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T9O, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T9O extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements View.OnClickListener {
    public final VideoSyncPanel a;
    public final BaseShortVideoContext b;
    public final RecyclerView c;
    public final Function0<Boolean> d;
    public final List<C0T9Q> e;
    public C0T9L f;
    public C0T9I g;
    public C0T9H h;
    public C0T9P i;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.e).size();
    }

    public final void LLLLJI() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        CommonItemView commonItemView;
        CommonItemView commonItemView2;
        CommonItemView commonItemView3;
        CommonItemView commonItemView4;
        CommonItemView commonItemView5;
        CommonItemView commonItemView6;
        CommonItemView commonItemView7;
        CommonItemView commonItemView8;
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("4>>>");
        C0T9I c0t9i = this.g;
        boolean z8 = true;
        if (c0t9i != null && (commonItemView8 = c0t9i.c) != null && commonItemView8.LJIIIZ()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        videoSyncModel.videoSyncStatusLog("OpenSync", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("9>>> isSyncOpen:");
        C0T9I c0t9i2 = this.g;
        if (c0t9i2 != null && (commonItemView7 = c0t9i2.c) != null && commonItemView7.LJIIIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        videoSyncModel.videoSyncStatusLog("ShareModel_isSyncOpen", StringBuilderCache.release(sb2));
        C0T9I c0t9i3 = this.g;
        if (c0t9i3 != null && (commonItemView6 = c0t9i3.c) != null && commonItemView6.LJIIIZ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        videoSyncModel.setIsOpenSync(z3);
        C0T9H c0t9h = this.h;
        if (c0t9h != null && (commonItemView5 = c0t9h.c) != null && commonItemView5.LJIIIZ()) {
            z4 = true;
        } else {
            z4 = false;
        }
        videoSyncModel.setOpenOriginal(z4);
        C0T9P c0t9p = this.i;
        if (c0t9p != null && (commonItemView4 = c0t9p.c) != null && commonItemView4.LJIIIZ()) {
            z5 = true;
        } else {
            z5 = false;
        }
        videoSyncModel.setOpenExclusive(z5);
        EditShareModel shareModel = this.b.getShareModel();
        C0T9I c0t9i4 = this.g;
        if (c0t9i4 != null && (commonItemView3 = c0t9i4.c) != null && commonItemView3.LJIIIZ()) {
            z6 = true;
        } else {
            z6 = false;
        }
        shareModel.setSyncOpen(z6);
        EditShareModel shareModel2 = this.b.getShareModel();
        C0T9H c0t9h2 = this.h;
        if (c0t9h2 != null && (commonItemView2 = c0t9h2.c) != null && commonItemView2.LJIIIZ()) {
            z7 = true;
        } else {
            z7 = false;
        }
        shareModel2.setOriginalOpen(z7);
        EditShareModel shareModel3 = this.b.getShareModel();
        C0T9P c0t9p2 = this.i;
        if (c0t9p2 == null || (commonItemView = c0t9p2.c) == null || !commonItemView.LJIIIZ()) {
            z8 = false;
        }
        shareModel3.setExclusiveOpen(z8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLLIL(this, view);
        } else {
            OperateMonitor.onClick(view, C0T9O.class.getName());
            LLLLIL(this, view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2145, parent, false);
        Object obj = ((ArrayList) this.e).get(i);
        if (Intrinsics.areEqual(obj, C0T9R.LIZ)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C0T9L c0t9l = new C0T9L(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this);
            this.f = c0t9l;
            Intrinsics.checkNotNull(c0t9l);
            return c0t9l;
        }
        if (Intrinsics.areEqual(obj, C0T9S.LIZ)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C0T9I c0t9i = new C0T9I(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this);
            this.g = c0t9i;
            Intrinsics.checkNotNull(c0t9i);
            return c0t9i;
        }
        if (Intrinsics.areEqual(obj, C0T9U.LIZ)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C0T9H c0t9h = new C0T9H(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this);
            this.h = c0t9h;
            Intrinsics.checkNotNull(c0t9h);
            return c0t9h;
        }
        if (Intrinsics.areEqual(obj, C0T9T.LIZ)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C0T9P c0t9p = new C0T9P(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this);
            this.i = c0t9p;
            Intrinsics.checkNotNull(c0t9p);
            return c0t9p;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void LLLLIL(C0T9O c0t9o, View view) {
        boolean z;
        ViewGroup vgRightContainer;
        ViewGroup vgRightContainer2;
        ViewGroup vgRightContainer3;
        ViewGroup vgRightContainer4;
        CommonItemView commonItemView;
        CommonItemView commonItemView2;
        CommonItemView commonItemView3;
        CommonItemView commonItemView4;
        C0T9P c0t9p;
        CommonItemView commonItemView5;
        VideoSyncStruct videoSyncStructLIZLLL;
        C0T9I c0t9i;
        CommonItemView commonItemView6;
        CommonItemView commonItemView7;
        CommonItemView commonItemView8;
        C0T9H c0t9h;
        CommonItemView commonItemView9;
        CommonItemView commonItemView10;
        MidVideoSyncPermissionStruct videoSyncPermissionStruct;
        CommonItemView commonItemView11;
        CommonItemView commonItemView12;
        CommonItemView commonItemView13;
        CommonItemView commonItemView14;
        CommonItemView commonItemView15;
        CommonItemView commonItemView16;
        C0T9H c0t9h2;
        CommonItemView commonItemView17;
        C0T9P c0t9p2;
        CommonItemView commonItemView18;
        CommonItemView commonItemView19;
        CommonItemView commonItemView20;
        CommonItemView commonItemView21;
        CommonItemView commonItemView22;
        CommonItemView commonItemView23;
        CommonItemView commonItemView24;
        CommonItemView commonItemView25;
        CommonItemView commonItemView26;
        Function0<Boolean> function0 = c0t9o.d;
        if (function0 != null && function0.invoke().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String simpleName = null;
        if (z) {
            C758960Tj9.LIZ(c0t9o.a);
        } else {
            C0T9L c0t9l = c0t9o.f;
            if (c0t9l != null && (commonItemView26 = c0t9l.c) != null) {
                vgRightContainer = commonItemView26.getVgRightContainer();
            } else {
                vgRightContainer = null;
            }
            if (!Intrinsics.areEqual(view, vgRightContainer)) {
                C0T9I c0t9i2 = c0t9o.g;
                if (c0t9i2 != null && (commonItemView25 = c0t9i2.c) != null) {
                    vgRightContainer2 = commonItemView25.getVgRightContainer();
                } else {
                    vgRightContainer2 = null;
                }
                if (Intrinsics.areEqual(view, vgRightContainer2)) {
                    C0T5E.LIZ("onclick >>> 1");
                } else {
                    C0T9H c0t9h3 = c0t9o.h;
                    if (c0t9h3 != null && (commonItemView24 = c0t9h3.c) != null) {
                        vgRightContainer3 = commonItemView24.getVgRightContainer();
                    } else {
                        vgRightContainer3 = null;
                    }
                    if (Intrinsics.areEqual(view, vgRightContainer3)) {
                        C0T5E.LIZ("onclick >>> 2");
                    } else {
                        C0T9P c0t9p3 = c0t9o.i;
                        if (c0t9p3 != null && (commonItemView23 = c0t9p3.c) != null) {
                            vgRightContainer4 = commonItemView23.getVgRightContainer();
                        } else {
                            vgRightContainer4 = null;
                        }
                        if (Intrinsics.areEqual(view, vgRightContainer4)) {
                            C0T5E.LIZ("onclick >>> 3");
                        } else {
                            C0T9L c0t9l2 = c0t9o.f;
                            if (c0t9l2 != null) {
                                commonItemView = c0t9l2.c;
                            } else {
                                commonItemView = null;
                            }
                            if (Intrinsics.areEqual(view, commonItemView)) {
                                C0T9L c0t9l3 = c0t9o.f;
                                if (c0t9l3 != null && (commonItemView22 = c0t9l3.c) != null) {
                                    commonItemView22.setChecked(!commonItemView22.LJIIIZ());
                                    Intrinsics.checkNotNullExpressionValue(c0t9o.b.getPublishModel(), "getPublishModel(...)");
                                    commonItemView22.LJIIIZ();
                                    BeautyMeImagesSyncMob.LIZ(!commonItemView22.LJIIIZ(), commonItemView22.LJIIIZ(), true);
                                }
                            } else {
                                C0T9I c0t9i3 = c0t9o.g;
                                if (c0t9i3 != null) {
                                    commonItemView2 = c0t9i3.c;
                                } else {
                                    commonItemView2 = null;
                                }
                                String str = "on";
                                if (Intrinsics.areEqual(view, commonItemView2)) {
                                    C0T9I c0t9i4 = c0t9o.g;
                                    if (c0t9i4 != null && (commonItemView16 = c0t9i4.c) != null) {
                                        commonItemView16.setChecked(!commonItemView16.LJIIIZ());
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onclick >>> syncVideoViewHolder >>> isChecked = ");
                                        sb.append(commonItemView16.LJIIIZ());
                                        C0T5E.LIZ(StringBuilderCache.release(sb));
                                        if (!commonItemView16.LJIIIZ() && (c0t9h2 = c0t9o.h) != null && (commonItemView17 = c0t9h2.c) != null && commonItemView17.LJIIIZ()) {
                                            C0T9H c0t9h4 = c0t9o.h;
                                            if (c0t9h4 != null && (commonItemView21 = c0t9h4.c) != null) {
                                                commonItemView21.setChecked(false);
                                            }
                                            C0T9P c0t9p4 = c0t9o.i;
                                            if ((c0t9p4 != null && (commonItemView20 = c0t9p4.c) != null && !commonItemView20.LJIIIZ()) || (c0t9p2 = c0t9o.i) == null || (commonItemView18 = c0t9p2.c) == null || commonItemView18.getVisibility() != 0) {
                                                CreativeStyleToastFactory.LJ(c0t9o.c.getContext(), R.string.__res_0x7f11b980, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                            } else {
                                                C0T9P c0t9p5 = c0t9o.i;
                                                if (c0t9p5 != null && (commonItemView19 = c0t9p5.c) != null) {
                                                    commonItemView19.setChecked(false);
                                                }
                                                CreativeStyleToastFactory.LJ(c0t9o.c.getContext(), R.string.__res_0x7f11b97f, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                            }
                                        }
                                        c0t9o.LLLLJI();
                                        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
                                        BaseShortVideoContext baseShortVideoContext = c0t9o.b;
                                        xiguaVideoSyncHelper.getClass();
                                        VideoSyncStruct videoSyncStructLIZLLL2 = XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext);
                                        if (videoSyncStructLIZLLL2 != null) {
                                            int value = VideoSyncSwitchType.SYNC.getValue();
                                            if (!commonItemView16.LJIIIZ()) {
                                                str = "off";
                                            }
                                            VideoSyncMob.LIZ(value, str, videoSyncStructLIZLLL2, true);
                                        }
                                    }
                                } else {
                                    C0T9H c0t9h5 = c0t9o.h;
                                    if (c0t9h5 != null) {
                                        commonItemView3 = c0t9h5.c;
                                    } else {
                                        commonItemView3 = null;
                                    }
                                    if (Intrinsics.areEqual(view, commonItemView3)) {
                                        C0T9H c0t9h6 = c0t9o.h;
                                        if (c0t9h6 != null && (commonItemView10 = c0t9h6.c) != null) {
                                            XiguaVideoSyncHelper xiguaVideoSyncHelper2 = XiguaVideoSyncHelper.LIZ;
                                            BaseShortVideoContext baseShortVideoContext2 = c0t9o.b;
                                            xiguaVideoSyncHelper2.getClass();
                                            VideoSyncStruct videoSyncStructLIZLLL3 = XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext2);
                                            if (videoSyncStructLIZLLL3 != null && (videoSyncPermissionStruct = videoSyncStructLIZLLL3.getVideoSyncPermissionStruct()) != null && Intrinsics.areEqual(videoSyncPermissionStruct.getClaimOriginPermission(), Boolean.TRUE)) {
                                                commonItemView10.setChecked(!commonItemView10.LJIIIZ());
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("onclick >>> videoOriginalViewHolder >>> 2 >>> isChecked = ");
                                                sb2.append(commonItemView10.LJIIIZ());
                                                C0T5E.LIZ(StringBuilderCache.release(sb2));
                                                if (commonItemView10.LJIIIZ()) {
                                                    C0T9I c0t9i5 = c0t9o.g;
                                                    if (c0t9i5 != null && (commonItemView14 = c0t9i5.c) != null && !commonItemView14.LJIIIZ()) {
                                                        C0T9I c0t9i6 = c0t9o.g;
                                                        if (c0t9i6 != null && (commonItemView15 = c0t9i6.c) != null) {
                                                            commonItemView15.setChecked(true);
                                                        }
                                                        CreativeStyleToastFactory.LJ(c0t9o.c.getContext(), R.string.__res_0x7f11b982, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                                    }
                                                    C0T9I c0t9i7 = c0t9o.g;
                                                    if (c0t9i7 != null && (commonItemView13 = c0t9i7.c) != null) {
                                                        commonItemView13.setChecked(true);
                                                    }
                                                } else {
                                                    C0T9P c0t9p6 = c0t9o.i;
                                                    if (c0t9p6 != null && (commonItemView11 = c0t9p6.c) != null && commonItemView11.LJIIIZ()) {
                                                        C0T9P c0t9p7 = c0t9o.i;
                                                        if (c0t9p7 != null && (commonItemView12 = c0t9p7.c) != null) {
                                                            commonItemView12.setChecked(false);
                                                        }
                                                        CreativeStyleToastFactory.LJ(c0t9o.c.getContext(), R.string.__res_0x7f11b97e, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                                    }
                                                }
                                                c0t9o.LLLLJI();
                                                VideoSyncStruct videoSyncStructLIZLLL4 = XiguaVideoSyncHelper.LIZLLL(c0t9o.b);
                                                if (videoSyncStructLIZLLL4 != null) {
                                                    int value2 = VideoSyncSwitchType.ORIGINAL.getValue();
                                                    if (!commonItemView10.LJIIIZ()) {
                                                        str = "off";
                                                    }
                                                    VideoSyncMob.LIZ(value2, str, videoSyncStructLIZLLL4, true);
                                                }
                                            } else {
                                                C0T5E.LIZ("onclick >>> videoOriginalViewHolder >>> 1 >>> no permission");
                                                commonItemView10.setChecked(false);
                                                CreativeStyleToastFactory.LJ(c0t9o.c.getContext(), R.string.__res_0x7f11b974, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                            }
                                        }
                                    } else {
                                        C0T9P c0t9p8 = c0t9o.i;
                                        if (c0t9p8 != null) {
                                            commonItemView4 = c0t9p8.c;
                                        } else {
                                            commonItemView4 = null;
                                        }
                                        if (Intrinsics.areEqual(view, commonItemView4) && (c0t9p = c0t9o.i) != null && (commonItemView5 = c0t9p.c) != null) {
                                            XiguaVideoSyncHelper xiguaVideoSyncHelper3 = XiguaVideoSyncHelper.LIZ;
                                            BaseShortVideoContext baseShortVideoContext3 = c0t9o.b;
                                            xiguaVideoSyncHelper3.getClass();
                                            VideoSyncStruct videoSyncStructLIZLLL5 = XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext3);
                                            if (videoSyncStructLIZLLL5 != null && videoSyncStructLIZLLL5.getLandScapeStatus() == VideoLandscapeStatus.PORTRAIT.getValue()) {
                                                C0T5E.LIZ("onclick >>> videoExclusiveViewHolder >>> 1 >>> is vertical");
                                                CreativeStyleToastFactory.LJ(commonItemView5.getContext(), R.string.__res_0x7f11b970, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                            } else {
                                                VideoSyncStruct videoSyncStructLIZLLL6 = XiguaVideoSyncHelper.LIZLLL(c0t9o.b);
                                                if ((videoSyncStructLIZLLL6 == null || videoSyncStructLIZLLL6.getVideoLength() < 60.0f) && (videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(c0t9o.b)) != null && videoSyncStructLIZLLL.getLandScapeStatus() == VideoLandscapeStatus.LANDSCAPE.getValue()) {
                                                    C0T5E.LIZ("onclick >>> videoExclusiveViewHolder >>> 2 >>> too short");
                                                    CreativeStyleToastFactory.LJ(commonItemView5.getContext(), R.string.__res_0x7f11b971, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                                } else {
                                                    commonItemView5.setChecked(!commonItemView5.LJIIIZ());
                                                    VideoSyncModel.INSTANCE.setOpenExclusive(commonItemView5.LJIIIZ());
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("onclick >>> videoExclusiveViewHolder >>> 3 >>> isChecked = ");
                                                    sb3.append(commonItemView5.LJIIIZ());
                                                    C0T5E.LIZ(StringBuilderCache.release(sb3));
                                                    if ((commonItemView5.LJIIIZ() && (c0t9h = c0t9o.h) != null && (commonItemView9 = c0t9h.c) != null && !commonItemView9.LJIIIZ()) || ((c0t9i = c0t9o.g) != null && (commonItemView6 = c0t9i.c) != null && !commonItemView6.LJIIIZ())) {
                                                        C0T9H c0t9h7 = c0t9o.h;
                                                        if (c0t9h7 != null && (commonItemView8 = c0t9h7.c) != null) {
                                                            commonItemView8.setChecked(true);
                                                        }
                                                        C0T9I c0t9i8 = c0t9o.g;
                                                        if (c0t9i8 != null && (commonItemView7 = c0t9i8.c) != null) {
                                                            commonItemView7.setChecked(true);
                                                        }
                                                        CreativeStyleToastFactory.LJ(c0t9o.c.getContext(), R.string.__res_0x7f11b981, CreativeStyleToastFactory.ToastScene.PUBLISH);
                                                    }
                                                    c0t9o.LLLLJI();
                                                    VideoSyncStruct videoSyncStructLIZLLL7 = XiguaVideoSyncHelper.LIZLLL(c0t9o.b);
                                                    if (videoSyncStructLIZLLL7 != null) {
                                                        int value3 = VideoSyncSwitchType.EXCLUSIVE.getValue();
                                                        if (!commonItemView5.LJIIIZ()) {
                                                            str = "off";
                                                        }
                                                        VideoSyncMob.LIZ(value3, str, videoSyncStructLIZLLL7, true);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(c0t9o.toString());
                sb4.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb4.append(simpleName);
                sb4.append(',');
                sb4.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb4.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoSyncItemListAdapter", "com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncItemListAdapter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        VideoSyncStruct videoSyncStructLIZLLL;
        boolean z;
        boolean z2;
        MidVideoSyncPermissionStruct videoSyncPermissionStruct;
        VideoSyncStruct videoSyncStructLIZLLL2;
        MidVideoSyncPermissionStruct videoSyncPermissionStruct2;
        boolean z3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C0T9L) {
            C0T9L c0t9l = (C0T9L) holder;
            List<C0T9Q> list = this.e;
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                z3 = false;
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual(it.next(), C0T9R.LIZ)) {
                        z3 = true;
                        break;
                    }
                }
                z3 = false;
            }
            DmtSettingSwitch switchRight = c0t9l.c.getSwitchRight();
            if (switchRight != null) {
                switchRight.setTrackTintList(c0t9l.c.getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
            }
            c0t9l.c.setLeftIcon(R.drawable.__res_0x7f083139);
            c0t9l.c.setLeftText("发布至轻颜");
            c0t9l.c.setDesc("作品发布后同时发布至轻颜");
            TextView tvwLeft = c0t9l.c.getTvwLeft();
            if (tvwLeft != null) {
                tvwLeft.setTypeface(Typeface.DEFAULT_BOLD);
            }
            if (!z3) {
                c0t9l.d.setVisibility(8);
            }
            CommonItemView commonItemView = c0t9l.c;
            Intrinsics.checkNotNullExpressionValue(c0t9l.a.getPublishModel(), "getPublishModel(...)");
            commonItemView.setChecked(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0t9l.c, c0t9l.b);
            CommonItemView commonItemView2 = c0t9l.c;
            String string = commonItemView2.getContext().getString(R.string.__res_0x7f11b959);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            XiguaVideoSyncHelper.LIZ(commonItemView2, string, new ACListenerS55S0100000_18(c0t9l, 13));
            BeautyMeImagesSyncMob.LIZIZ(c0t9l.c.LJIIIZ(), true);
            return;
        }
        if (holder instanceof C0T9I) {
            C0T9I c0t9i = (C0T9I) holder;
            DmtSettingSwitch switchRight2 = c0t9i.c.getSwitchRight();
            if (switchRight2 != null) {
                switchRight2.setTrackTintList(c0t9i.c.getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
            }
            c0t9i.c.setLeftIcon(R.drawable.__res_0x7f083206);
            if (C0T9W.LIZIZ()) {
                CommonItemView commonItemView3 = c0t9i.c;
                Lazy lazy = PublishVideoSyncXiguaTextExperiment.LIZIZ;
                commonItemView3.setLeftText(((C0T9G) lazy.getValue()).LIZLLL());
                if (((SyncVideoViewDescStruct) SyncVideoViewDescSettings.LIZIZ.getValue()).getShouldShow()) {
                    c0t9i.c.setDesc(((C0T9G) lazy.getValue()).LIZJ());
                }
            } else {
                CommonItemView commonItemView4 = c0t9i.c;
                String stringValue = SettingsManager.getInstance().getStringValue("afd_publish_sync_cell_title", "发布至西瓜视频和今日头条");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                commonItemView4.setLeftText(stringValue);
                Lazy lazy2 = SyncVideoViewDescSettings.LIZIZ;
                if (((SyncVideoViewDescStruct) lazy2.getValue()).getShouldShow()) {
                    c0t9i.c.setDesc(((SyncVideoViewDescStruct) lazy2.getValue()).getText());
                }
            }
            TextView tvwLeft2 = c0t9i.c.getTvwLeft();
            if (tvwLeft2 != null) {
                tvwLeft2.setTypeface(Typeface.DEFAULT_BOLD);
            }
            c0t9i.c.setChecked(VideoSyncModel.INSTANCE.isOpenSync());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0t9i.c, c0t9i.b);
            CommonItemView commonItemView5 = c0t9i.c;
            String string2 = commonItemView5.getContext().getString(R.string.__res_0x7f11b959);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            XiguaVideoSyncHelper.LIZ(commonItemView5, string2, new ACListenerS55S0100000_18(c0t9i, 20));
            return;
        }
        if (holder instanceof C0T9H) {
            C0T9H c0t9h = (C0T9H) holder;
            List<C0T9Q> list2 = this.e;
            if ((list2 instanceof Collection) && ((ArrayList) list2).isEmpty()) {
                z = false;
            } else {
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), C0T9T.LIZ)) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            DmtSettingSwitch switchRight3 = c0t9h.c.getSwitchRight();
            if (switchRight3 != null) {
                switchRight3.setTrackTintList(c0t9h.c.getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
            }
            c0t9h.c.setLeftIcon(R.drawable.__res_0x7f087453);
            CommonItemView commonItemView6 = c0t9h.c;
            commonItemView6.setLeftText(commonItemView6.getContext().getString(R.string.__res_0x7f11b931));
            XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
            BaseShortVideoContext baseShortVideoContext = c0t9h.a;
            xiguaVideoSyncHelper.getClass();
            Boolean boolLJFF = XiguaVideoSyncHelper.LJFF(baseShortVideoContext);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLJFF, bool)) {
                c0t9h.c.getTvwLeft().setAlpha(0.6f);
            } else {
                c0t9h.c.getTvwLeft().setAlpha(1.0f);
            }
            CommonItemView commonItemView7 = c0t9h.c;
            VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
            if (videoSyncModel.isOpenOriginal() && (videoSyncStructLIZLLL2 = XiguaVideoSyncHelper.LIZLLL(c0t9h.a)) != null && (videoSyncPermissionStruct2 = videoSyncStructLIZLLL2.getVideoSyncPermissionStruct()) != null && Intrinsics.areEqual(videoSyncPermissionStruct2.getClaimOriginPermission(), bool)) {
                z2 = true;
            } else {
                z2 = false;
            }
            commonItemView7.setChecked(z2);
            TextView tvwLeft3 = c0t9h.c.getTvwLeft();
            if (tvwLeft3 != null) {
                tvwLeft3.setTypeface(Typeface.DEFAULT_BOLD);
            }
            if (!z) {
                c0t9h.d.setVisibility(8);
            }
            VideoSyncStruct videoSyncStructLIZLLL3 = XiguaVideoSyncHelper.LIZLLL(c0t9h.a);
            if (videoSyncStructLIZLLL3 != null && (videoSyncPermissionStruct = videoSyncStructLIZLLL3.getVideoSyncPermissionStruct()) != null && Intrinsics.areEqual(videoSyncPermissionStruct.getClaimOriginPermission(), bool)) {
                c0t9h.c.setAlpha(1.0f);
            } else {
                c0t9h.c.setAlpha(0.5f);
            }
            if (Intrinsics.areEqual(XiguaVideoSyncHelper.LJFF(c0t9h.a), bool)) {
                videoSyncModel.videoSyncStatusLog("VideoOriginalViewHolder bindView", "shortVideoContext.isImageEditModeInVideoContext() == true");
                CommonItemView commonItemView8 = c0t9h.c;
                commonItemView8.setDesc(commonItemView8.getContext().getString(R.string.__res_0x7f11b902));
            } else {
                VideoSyncStruct videoSyncStructLIZLLL4 = XiguaVideoSyncHelper.LIZLLL(c0t9h.a);
                if (videoSyncStructLIZLLL4 != null && videoSyncStructLIZLLL4.getRewardAuthorType() == MidVideoPlanStatus.NOT_JOINED.getValue()) {
                    videoSyncModel.videoSyncStatusLog("VideoOriginalViewHolder bindView", "rewardAuthorType == MidVideoPlanStatus.NOT_JOINED");
                    CommonItemView commonItemView9 = c0t9h.c;
                    commonItemView9.setDesc(commonItemView9.getContext().getString(R.string.__res_0x7f11b977));
                } else {
                    VideoSyncStruct videoSyncStructLIZLLL5 = XiguaVideoSyncHelper.LIZLLL(c0t9h.a);
                    if (videoSyncStructLIZLLL5 != null && videoSyncStructLIZLLL5.getRewardAuthorType() == MidVideoPlanStatus.JOINED.getValue()) {
                        videoSyncModel.videoSyncStatusLog("VideoOriginalViewHolder bindView", "rewardAuthorType == MidVideoPlanStatus.JOINED");
                        CommonItemView commonItemView10 = c0t9h.c;
                        commonItemView10.setDesc(commonItemView10.getContext().getString(R.string.__res_0x7f11b976));
                    } else {
                        VideoSyncStruct videoSyncStructLIZLLL6 = XiguaVideoSyncHelper.LIZLLL(c0t9h.a);
                        if (videoSyncStructLIZLLL6 != null && videoSyncStructLIZLLL6.getRewardAuthorType() == MidVideoPlanStatus.APPLYING.getValue()) {
                            videoSyncModel.videoSyncStatusLog("VideoOriginalViewHolder bindView", "rewardAuthorType == MidVideoPlanStatus.APPLYING");
                            CommonItemView commonItemView11 = c0t9h.c;
                            commonItemView11.setDesc(commonItemView11.getContext().getString(R.string.__res_0x7f11b975));
                        }
                    }
                }
            }
            c0t9h.c.getTvwDesc().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0t9h.c.getContext().getResources(), R.color.TextReverse3));
            c0t9h.c.getTvwDesc().setPadding(0, 0, 20, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0t9h.c, c0t9h.b);
            if (!Intrinsics.areEqual(XiguaVideoSyncHelper.LJFF(c0t9h.a), bool)) {
                CommonItemView commonItemView12 = c0t9h.c;
                String string3 = commonItemView12.getContext().getString(R.string.__res_0x7f11b931);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                XiguaVideoSyncHelper.LIZ(commonItemView12, string3, new ACListenerS55S0100000_18(c0t9h, 21));
            }
            if (!Intrinsics.areEqual(XiguaVideoSyncHelper.LJFF(c0t9h.a), bool)) {
                return;
            }
            c0t9h.c.setEnabled(false);
            return;
        }
        if (!(holder instanceof C0T9P)) {
            return;
        }
        C0T9P c0t9p = (C0T9P) holder;
        DmtSettingSwitch switchRight4 = c0t9p.c.getSwitchRight();
        if (switchRight4 != null) {
            switchRight4.setTrackTintList(c0t9p.c.getContext().getResources().getColorStateList(R.color.__res_0x7f0607ee));
        }
        c0t9p.c.setLeftIcon(R.drawable.__res_0x7f087452);
        CommonItemView commonItemView13 = c0t9p.c;
        commonItemView13.setLeftText(commonItemView13.getContext().getString(R.string.__res_0x7f11b917));
        CommonItemView commonItemView14 = c0t9p.c;
        VideoSyncModel videoSyncModel2 = VideoSyncModel.INSTANCE;
        commonItemView14.setChecked(videoSyncModel2.isOpenExclusive());
        TextView tvwLeft4 = c0t9p.c.getTvwLeft();
        if (tvwLeft4 != null) {
            tvwLeft4.setTypeface(Typeface.DEFAULT_BOLD);
        }
        XiguaVideoSyncHelper xiguaVideoSyncHelper2 = XiguaVideoSyncHelper.LIZ;
        BaseShortVideoContext baseShortVideoContext2 = c0t9p.a;
        xiguaVideoSyncHelper2.getClass();
        VideoSyncStruct videoSyncStructLIZLLL7 = XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext2);
        if (videoSyncStructLIZLLL7 != null && videoSyncStructLIZLLL7.getVideoLength() >= 60.0f && (videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(c0t9p.a)) != null && videoSyncStructLIZLLL.getLandScapeStatus() == VideoLandscapeStatus.LANDSCAPE.getValue()) {
            c0t9p.c.setAlpha(1.0f);
            c0t9p.c.setEnabled(true);
        } else {
            c0t9p.c.setAlpha(0.5f);
            c0t9p.c.setEnabled(false);
            c0t9p.c.setChecked(false);
            videoSyncModel2.setOpenExclusive(false);
        }
        c0t9p.d.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0t9p.c, c0t9p.b);
        c0t9p.c.setDesc(c0t9p.itemView.getContext().getString(R.string.__res_0x7f11b96f));
        c0t9p.c.getTvwDesc().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c0t9p.c.getContext().getResources(), R.color.TextReverse3));
        c0t9p.c.getTvwDesc().setPadding(0, 0, 20, 0);
        CommonItemView commonItemView15 = c0t9p.c;
        String string4 = commonItemView15.getContext().getString(R.string.__res_0x7f11b917);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        XiguaVideoSyncHelper.LIZ(commonItemView15, string4, new ACListenerS55S0100000_18(c0t9p, 14));
    }

    public C0T9O(VideoSyncPanel panel, BaseShortVideoContext shortVideoContext, RecyclerView parent, C0T9Q[] extendedItems, Function0<Boolean> function0, boolean z) {
        VideoSyncStruct videoSyncStructLIZLLL;
        MidVideoSyncPermissionStruct videoSyncPermissionStruct;
        C0TIK currentUser;
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(extendedItems, "extendedItems");
        this.a = panel;
        this.b = shortVideoContext;
        this.c = parent;
        this.d = function0;
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, extendedItems);
        if (extendedItems.length == 0 || C0T58.LIZ(shortVideoContext)) {
            VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
            videoSyncModel.videoSyncStatusLog("VideoSyncItemListAdapter itemList", "add other itemType");
            if (!z) {
                videoSyncModel.videoSyncStatusLog("VideoSyncItemListAdapter itemList", "add ItemType.SyncVideo");
                arrayList.add(C0T9S.LIZ);
            }
            if (!C0T9W.LIZ() || (currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser()) == null || currentUser.LIZIZ() != 1) {
                arrayList.add(C0T9U.LIZ);
            }
            XiguaVideoSyncHelper.LIZ.getClass();
            Boolean boolLJFF = XiguaVideoSyncHelper.LJFF(shortVideoContext);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolLJFF, bool) && (videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(shortVideoContext)) != null && (videoSyncPermissionStruct = videoSyncStructLIZLLL.getVideoSyncPermissionStruct()) != null && Intrinsics.areEqual(videoSyncPermissionStruct.isVideoExclusive(), bool)) {
                videoSyncModel.videoSyncStatusLog("VideoSyncItemListAdapter itemList", "add ItemType.VideoExclusive");
                arrayList.add(C0T9T.LIZ);
            }
        }
        this.e = arrayList;
    }
}
