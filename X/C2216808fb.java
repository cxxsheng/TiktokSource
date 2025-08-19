package X;

import Y.ACListenerS18S0200000_4;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.challenge.model.ChallengeRelatedPoi;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2216808fb extends RecyclerView.Adapter<C2216708fa> {
    public List<ChallengeRelatedPoi> a;
    public final Function3<PoiStruct, Boolean, Integer, Unit> b;
    public String c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2216808fb(List<ChallengeRelatedPoi> poiList, Function3<? super PoiStruct, ? super Boolean, ? super Integer, Unit> collectPoi) {
        Intrinsics.checkNotNullParameter(poiList, "poiList");
        Intrinsics.checkNotNullParameter(collectPoi, "collectPoi");
        this.a = poiList;
        this.b = collectPoi;
        this.c = "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d064b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2216708fa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws Resources.NotFoundException {
        String str;
        String addressStr;
        String str2;
        long jLJII;
        String str3;
        String strLIZ;
        final C2216708fa holder = (C2216708fa) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ChallengeRelatedPoi relatedPoi = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(relatedPoi, "relatedPoi");
        final boolean z = false;
        if (i == 0) {
            holder.d.setVisibility(0);
        } else {
            holder.d.setVisibility(8);
        }
        if (relatedPoi.LIZ() == null) {
            holder.e.setImageResource(R.color.__res_0x7f060040);
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(relatedPoi.LIZ()));
            lightenImageRequestBuilderLoad.into(holder.e);
            lightenImageRequestBuilderLoad.display();
        }
        final PoiStruct poiStructLIZJ = relatedPoi.LIZJ();
        DmtTextView dmtTextView = holder.f;
        Long lValueOf = null;
        if (poiStructLIZJ != null) {
            str = poiStructLIZJ.poiName;
        } else {
            str = null;
        }
        dmtTextView.setText(str);
        DmtTextView dmtTextView2 = holder.g;
        String string = holder.itemView.getContext().getResources().getString(R.string.__res_0x7f1110d0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str4 = String.format(string, Arrays.copyOf(new Object[]{C1HGI.LIZ(relatedPoi.LIZIZ())}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        dmtTextView2.setText(str4);
        DmtTextView dmtTextView3 = holder.h;
        if (poiStructLIZJ != null) {
            addressStr = poiStructLIZJ.getAddressStr();
        } else {
            addressStr = null;
        }
        dmtTextView3.setText(addressStr);
        if (poiStructLIZJ != null) {
            str2 = poiStructLIZJ.collectCount;
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            jLJII = 0;
        } else {
            if (poiStructLIZJ != null && (str3 = poiStructLIZJ.collectCount) != null) {
                lValueOf = Long.valueOf(Long.parseLong(str3));
            }
            jLJII = C0G0D.LJII(lValueOf);
        }
        DmtTextView dmtTextView4 = holder.k;
        if (jLJII == 0) {
            strLIZ = "";
        } else {
            strLIZ = C1HGI.LIZ(jLJII);
        }
        dmtTextView4.setText(strLIZ);
        if (poiStructLIZJ != null && poiStructLIZJ.getCollectStatus() == 1) {
            z = true;
            FrescoHelper.bindDrawableResource(holder.j, R.drawable.__res_0x7f080f60);
        } else {
            FrescoHelper.bindDrawableResource(holder.j, R.drawable.__res_0x7f080f5f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.i, new View.OnClickListener() { // from class: X.08Rt
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC2160608Rt.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC2160608Rt viewOnClickListenerC2160608Rt, View view) {
                viewOnClickListenerC2160608Rt.getClass();
                String simpleName = null;
                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                    if (!AccountProxyService.userService().isLogin()) {
                        Context context = holder.a.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        final C2216708fa c2216708fa = holder;
                        final PoiStruct poiStruct = poiStructLIZJ;
                        final boolean z2 = z;
                        final int i2 = i;
                        AccountProxyService.showLogin(context, "challenge_detail", "click_favorite_poi", null, new AccountProxyService.OnLoginCallback() { // from class: X.08Ru
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                CheckableImageView checkableImageView = c2216708fa.j;
                                checkableImageView.LJIIL(checkableImageView.getAlpha());
                                PoiStruct poiStruct2 = poiStruct;
                                if (poiStruct2 != null) {
                                    c2216708fa.c.invoke(poiStruct2, Boolean.valueOf(z2), Integer.valueOf(i2));
                                }
                            }
                        });
                    } else {
                        CheckableImageView checkableImageView = holder.j;
                        checkableImageView.LJIIL(checkableImageView.getAlpha());
                        PoiStruct poiStruct2 = poiStructLIZJ;
                        if (poiStruct2 != null) {
                            holder.c.invoke(poiStruct2, Boolean.valueOf(z), Integer.valueOf(i));
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ2 = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2160608Rt.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ2);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeRelatedPoiListAdapter$ChallengeRelatedPoiListViewHolder$bindData$1", "com_ss_android_ugc_aweme_challenge_ui_ChallengeRelatedPoiListAdapter$ChallengeRelatedPoiListViewHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS18S0200000_4(poiStructLIZJ, holder, 98));
    }
}
