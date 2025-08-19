package X;

import Y.ACListenerS17S0200000_3;
import Y.ACListenerS29S0200000_16;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Trace;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.BannerStruct;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.anchor.PublishPlayListActivity;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190401AhH extends AbstractC1334170kiK {
    public final C06UC v;
    public final boolean w;
    public final ArrayList<Object> x;
    public Integer y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.x.size();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj;
        if (i >= 0 && i < this.x.size()) {
            obj = this.x.get(i);
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, (Object) 100)) {
            return 100;
        }
        if (obj instanceof BannerStruct) {
            return 102;
        }
        if (obj instanceof SongListInfo) {
            return 101;
        }
        return super.getItemViewType(i);
    }

    public C2190401AhH(PublishPlayListActivity interaction, boolean z) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.v = interaction;
        this.w = z;
        this.x = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (i != 100) {
            if (i != 102) {
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2427, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2190411AhI(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2425, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1077170e1o(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2426, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C2190421AhJ(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Object obj;
        DuxCheckBox duxCheckBox;
        boolean z;
        float f;
        String nickname;
        String str = null;
        if (i >= 0 && i < this.x.size() && (obj = this.x.get(i)) != null) {
            if (viewHolder instanceof C2190421AhJ) {
                C2190421AhJ c2190421AhJ = (C2190421AhJ) viewHolder;
                c2190421AhJ.b.setText(AccountProxyService.userService().getCurUser().getNickname());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2190421AhJ.a, new ACListenerS41S0100000_3(c2190421AhJ.c, 314));
                return;
            }
            if ((viewHolder instanceof C2190411AhI) && (obj instanceof SongListInfo)) {
                C2190411AhI c2190411AhI = (C2190411AhI) viewHolder;
                final SongListInfo songListInfo = (SongListInfo) obj;
                c2190411AhI.getClass();
                Intrinsics.checkNotNullParameter(songListInfo, "songListInfo");
                if (c2190411AhI.g.w) {
                    DuxCheckBox duxCheckBox2 = c2190411AhI.f;
                    if (duxCheckBox2 != null) {
                        duxCheckBox2.setVisibility(0);
                    }
                    TextView textView = c2190411AhI.d;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                } else {
                    DuxCheckBox duxCheckBox3 = c2190411AhI.f;
                    if (duxCheckBox3 != null) {
                        duxCheckBox3.setVisibility(8);
                    }
                    TextView textView2 = c2190411AhI.d;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                }
                c2190411AhI.b.setText(songListInfo.getTitle());
                TextView textView3 = c2190411AhI.c;
                String string = c2190411AhI.itemView.getContext().getString(R.string.__res_0x7f11604c, Long.valueOf(songListInfo.getSongCount()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SongListOwnerInfo ownerInfo = songListInfo.getOwnerInfo();
                if (ownerInfo != null && (nickname = ownerInfo.getNickname()) != null && nickname.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(string);
                    sb.append(" | ");
                    sb.append(nickname);
                    string = StringBuilderCache.release(sb);
                }
                textView3.setText(string);
                RemoteImageView remoteImageView = c2190411AhI.e;
                float f2 = 1.0f;
                if (remoteImageView != null) {
                    List<String> urlList = songListInfo.getPicUrl().getUrlList();
                    if (urlList != null) {
                        str = (String) CollectionsKt___CollectionsKt.first((List) urlList);
                    }
                    remoteImageView.setImageURI(str);
                    if (songListInfo.isInvalid()) {
                        f = 0.5f;
                    } else {
                        f = 1.0f;
                    }
                    remoteImageView.setAlpha(f);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2190411AhI.a, new ACListenerS17S0200000_3(c2190411AhI.g, songListInfo, 67));
                TextView textView4 = c2190411AhI.d;
                C2190401AhH c2190401AhH = c2190411AhI.g;
                if (songListInfo.isEmpty()) {
                    f2 = 0.34f;
                }
                textView4.setAlpha(f2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS17S0200000_3(c2190401AhH, songListInfo, 68));
                final C2190401AhH c2190401AhH2 = c2190411AhI.g;
                if (!c2190401AhH2.w || (duxCheckBox = c2190411AhI.f) == null) {
                    return;
                }
                String strN2 = c2190401AhH2.v.n2();
                if (strN2 != null && Intrinsics.areEqual(strN2, songListInfo.getId())) {
                    z = true;
                } else {
                    z = false;
                }
                duxCheckBox.setChecked(z);
                if (songListInfo.isEmpty()) {
                    duxCheckBox.setEnabled(false);
                } else {
                    duxCheckBox.setEnabled(true);
                }
                duxCheckBox.setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.0QcR
                    @Override // X.InterfaceC675100QTh
                    public final void LIZ(DuxCheckBox buttonView, boolean z2) {
                        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                        this.LIZ.v.LLF(songListInfo, z2);
                    }
                });
                return;
            }
            if (!(viewHolder instanceof C1077170e1o) || !(obj instanceof BannerStruct)) {
                return;
            }
            final C1077170e1o c1077170e1o = (C1077170e1o) viewHolder;
            BannerStruct info = (BannerStruct) obj;
            c1077170e1o.getClass();
            Intrinsics.checkNotNullParameter(info, "info");
            int i2 = c1077170e1o.b.v.getContext().getResources().getConfiguration().orientation;
            Integer num = c1077170e1o.b.y;
            if (num == null || num.intValue() != i2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(c1077170e1o.a.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1b
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        c1077170e1o.a.getLayoutParams().height = (int) (c1077170e1o.a.getWidth() * 0.25f);
                        c1077170e1o.a.requestLayout();
                        c1077170e1o.a.invalidate();
                        if (c1077170e1o.a.getViewTreeObserver().isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(c1077170e1o.a.getViewTreeObserver(), this);
                        }
                        String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077040e1b.class.getName());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("predraw false ");
                        sb2.append(strCheckClassName);
                        Trace.beginSection(StringBuilderCache.release(sb2));
                        OnPreDrawLancet.cancelCount++;
                        C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("predraw false ");
                        sb3.append(strCheckClassName);
                        ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb3));
                        if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                            OnPreDrawLancet.cancelCount = 0;
                            int i3 = OnPreDrawLancet.reportCount;
                            OnPreDrawLancet.reportCount = i3 + 1;
                            if (i3 % ReportExperiment.MASK_REPORT == 0) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("OnPreDrawLancet ");
                                sb4.append(strCheckClassName);
                                Ensure.ensureNotReachHere(StringBuilderCache.release(sb4));
                                FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                            }
                        }
                        Trace.endSection();
                        return false;
                    }
                });
                c1077170e1o.b.y = Integer.valueOf(i2);
            }
            FrescoHelper.LJIIJJI(info.getBannerUrl(), c1077170e1o.a);
            RemoteImageView remoteImageView2 = c1077170e1o.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1077170e1o.itemView.getContext().getString(R.string.__res_0x7f11604a));
            sb2.append(',');
            sb2.append(info.getTitle());
            remoteImageView2.setContentDescription(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1077170e1o.a, new ACListenerS29S0200000_16(c1077170e1o.b, info, 41));
        }
    }
}
