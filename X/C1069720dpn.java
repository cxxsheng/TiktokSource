package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostProfile;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.time.Time;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.SearchLVContainerExp;
import com.ss.android.ugc.aweme.favorites.exp.LVTheaterTabLargeFontExp;
import com.ss.android.ugc.aweme.favorites.model.CompassInfo;
import com.ss.ugc.aweme.PayInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069720dpn extends RecyclerView.ViewHolder implements InterfaceC1031100cpV {
    public static final /* synthetic */ int o = 0;
    public final Fragment a;
    public final Bundle b;
    public final InterfaceC1031150cpa c;
    public final RemoteImageView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final LinearLayout h;
    public final DuxImageView i;
    public final DuxTextView j;
    public final DuxTextView k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public CompassInfo f2895m;
    public final C1031160cpb n;

    public final Map<String, String> h2() {
        String string;
        String title;
        String compassId;
        String albumId;
        Bundle bundle = this.b;
        Integer numValueOf = null;
        String str = "";
        if (bundle != null) {
            string = bundle.getString("previous_page", "");
        } else {
            string = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("previous_page", string);
        linkedHashMap.put("enter_from", "personal_homepage");
        linkedHashMap.put("cell_type", "long_video_card");
        C1695740u7V c1695740u7V = CompassInfo.Companion;
        CompassInfo compassInfo = this.f2895m;
        if (compassInfo != null) {
            numValueOf = Integer.valueOf(compassInfo.getAlbumType());
        }
        c1695740u7V.getClass();
        linkedHashMap.put("ysz_type", C1695740u7V.LIZ(numValueOf));
        CompassInfo compassInfo2 = this.f2895m;
        if (compassInfo2 == null || (title = compassInfo2.getTitle()) == null) {
            title = "";
        }
        linkedHashMap.put("ysz_name", title);
        CompassInfo compassInfo3 = this.f2895m;
        if (compassInfo3 == null || (compassId = compassInfo3.getCompassId()) == null) {
            compassId = "";
        }
        linkedHashMap.put("ysz_cid", compassId);
        CompassInfo compassInfo4 = this.f2895m;
        if (compassInfo4 != null && (albumId = compassInfo4.getAlbumId()) != null) {
            str = albumId;
        }
        linkedHashMap.put("album_id", str);
        return linkedHashMap;
    }

    public final void j2() {
        k2((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title), 15.0f);
        k2((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xkx), 10.0f);
        k2((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s_j_res_0x7f0a7e9a), 13.0f);
        k2((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tje), 13.0f);
        k2((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s6i), 10.0f);
        k2((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h3c), 12.0f);
    }

    @Override // X.InterfaceC1031100cpV
    public final void Q1() {
        String albumItemId;
        String string;
        String imprId;
        String albumItemId2;
        String albumId;
        Integer numValueOf;
        String imprId2;
        String albumItemId3;
        PayInfo payInfo;
        LogPbBean logPb;
        PayInfo payInfo2;
        LogPbBean logPb2;
        j2();
        CompassInfo compassInfo = this.f2895m;
        Integer numValueOf2 = null;
        if (compassInfo != null) {
            albumItemId = compassInfo.getAlbumItemId();
        } else {
            albumItemId = null;
        }
        if (!TextUtils.equals(albumItemId, "")) {
            CompassInfo compassInfo2 = this.f2895m;
            if (compassInfo2 != null && compassInfo2.getHasSendMob()) {
                return;
            }
            CompassInfo compassInfo3 = this.f2895m;
            if (compassInfo3 != null) {
                compassInfo3.setHasSendMob(true);
            }
            Bundle bundle = this.b;
            if (bundle != null) {
                string = bundle.getString("previous_page", "");
            } else {
                string = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            CompassInfo compassInfo4 = this.f2895m;
            if (compassInfo4 != null && (logPb2 = compassInfo4.getLogPb()) != null) {
                imprId = logPb2.getImprId();
            } else {
                imprId = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", imprId);
            eventMapBuilderNewBuilder.appendParam("previous_page", string);
            eventMapBuilderNewBuilder.appendParam("enter_from", "collection_video");
            CompassInfo compassInfo5 = this.f2895m;
            if (compassInfo5 != null) {
                albumItemId2 = compassInfo5.getAlbumItemId();
            } else {
                albumItemId2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", albumItemId2);
            eventMapBuilderNewBuilder.appendParam("group_source", 24);
            CompassInfo compassInfo6 = this.f2895m;
            if (compassInfo6 != null) {
                albumId = compassInfo6.getAlbumId();
            } else {
                albumId = null;
            }
            eventMapBuilderNewBuilder.appendParam("album_id", albumId);
            CompassInfo compassInfo7 = this.f2895m;
            if (compassInfo7 != null && (payInfo2 = compassInfo7.getPayInfo()) != null) {
                numValueOf = Integer.valueOf(payInfo2.payType);
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("payment_type", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_lv_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolder", "mobLongVideoShow", "()V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            CompassInfo compassInfo8 = this.f2895m;
            if (compassInfo8 != null && (logPb = compassInfo8.getLogPb()) != null) {
                imprId2 = logPb.getImprId();
            } else {
                imprId2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("log_pb", imprId2);
            eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
            CompassInfo compassInfo9 = this.f2895m;
            if (compassInfo9 != null) {
                albumItemId3 = compassInfo9.getAlbumItemId();
            } else {
                albumItemId3 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("group_id", albumItemId3);
            eventMapBuilderNewBuilder2.appendParam(h2());
            eventMapBuilderNewBuilder2.appendParam("group_source", 24);
            CompassInfo compassInfo10 = this.f2895m;
            if (compassInfo10 != null && (payInfo = compassInfo10.getPayInfo()) != null) {
                numValueOf2 = Integer.valueOf(payInfo.payType);
            }
            eventMapBuilderNewBuilder2.appendParam("payment_type", numValueOf2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_ip_cell_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolder", "mobLongVideoShow", "()V", "0");
        }
    }

    public final void i2(String str) {
        int i;
        int i2;
        String albumItemId;
        Integer numValueOf;
        if (this.f2895m == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(h2());
        eventMapBuilderNewBuilder.appendParam("area", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("collection_ip_cell_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolder", "com.ss.android.ugc.aweme.favorites.viewholder.CompassCollectViewHolder", "openCompass", "(Ljava/lang/String;)V", "0");
        CompassInfo compassInfo = this.f2895m;
        if (compassInfo != null && compassInfo.getStatus() == 1) {
            CompassInfo compassInfo2 = this.f2895m;
            String albumId = null;
            if (compassInfo2 != null && (numValueOf = Integer.valueOf(compassInfo2.getAlbumType())) != null && numValueOf.intValue() == 2) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (((Number) SearchLVContainerExp.LIZ.getValue()).intValue() > 0) {
                InterfaceC1031150cpa interfaceC1031150cpa = this.c;
                if (interfaceC1031150cpa != null) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    CompassInfo compassInfo3 = this.f2895m;
                    Intrinsics.checkNotNull(compassInfo3);
                    interfaceC1031150cpa.LIZ(context, compassInfo3, SearchLVContainerExp.LIZ());
                    return;
                }
                return;
            }
            CompassInfo compassInfo4 = this.f2895m;
            if (compassInfo4 != null) {
                albumItemId = compassInfo4.getAlbumItemId();
            } else {
                albumItemId = null;
            }
            if (!TextUtils.equals(albumItemId, "")) {
                Context context2 = this.itemView.getContext();
                CompassInfo compassInfo5 = this.f2895m;
                if (compassInfo5 != null) {
                    albumId = compassInfo5.getSchemeUrl();
                }
                SmartRouter.buildRoute(context2, albumId).open();
                return;
            }
            Context context3 = this.itemView.getContext();
            StringBuilder sb = new StringBuilder("//long_video_media?album_id=");
            CompassInfo compassInfo6 = this.f2895m;
            if (compassInfo6 != null) {
                albumId = compassInfo6.getAlbumId();
            }
            sb.append(albumId);
            sb.append("&eid=&seq=");
            sb.append(i2);
            SmartRouter.buildRoute(context3, sb.toString()).open();
            return;
        }
        Context context4 = this.itemView.getContext();
        Context context5 = this.itemView.getContext();
        CompassInfo compassInfo7 = this.f2895m;
        if (compassInfo7 != null && compassInfo7.getStatus() == 0) {
            i = R.string.__res_0x7f117d5a;
        } else {
            i = R.string.__res_0x7f117d58;
        }
        DmtToast.makeNeutralToast(context4, context5.getString(i)).show();
    }

    @Override // X.InterfaceC1031100cpV
    public final void B0(CompassInfo data) {
        boolean z;
        int i;
        IHostProfile iHostProfile;
        Intrinsics.checkNotNullParameter(data, "data");
        j2();
        this.f2895m = data;
        LinearLayout mPlayBtnContainer = this.h;
        Intrinsics.checkNotNullExpressionValue(mPlayBtnContainer, "mPlayBtnContainer");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPlayBtnContainer, new ACListenerS16S0200000_2(mPlayBtnContainer, this, 482));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 483));
        CompassInfo compassInfo = this.f2895m;
        if (compassInfo != null) {
            this.e.setText(compassInfo.getTitle());
            FrescoHelper.LJIIJJI(compassInfo.getCoverUrl(), this.d);
            DuxTextView duxTextView = this.g;
            C1695740u7V c1695740u7V = CompassInfo.Companion;
            Integer numValueOf = Integer.valueOf(compassInfo.getAlbumType());
            c1695740u7V.getClass();
            duxTextView.setText(C1695740u7V.LIZ(numValueOf));
            this.f.setText(compassInfo.getCasts());
            if (compassInfo.getStatus() == 1) {
                z = true;
            } else {
                z = false;
            }
            this.i.setSelected(z);
            if (LVTheaterTabLargeFontExp.LIZ() && (iHostProfile = (IHostProfile) ServiceManager.getService(IHostProfile.class)) != null) {
                iHostProfile.LL(this.i, 15, 15);
            }
            this.j.setSelected(z);
            DuxTextView duxTextView2 = this.j;
            Context context = this.itemView.getContext();
            int status = compassInfo.getStatus();
            if (status != 0) {
                if (status != 2) {
                    i = R.string.__res_0x7f117d56;
                } else {
                    i = R.string.__res_0x7f117d57;
                }
            } else {
                i = R.string.__res_0x7f117d59;
            }
            duxTextView2.setText(context.getString(i));
            IRelatedVideoService iRelatedVideoService = IRelatedVideoService.Companion.get();
            DuxTextView mPayTag = this.k;
            Intrinsics.checkNotNullExpressionValue(mPayTag, "mPayTag");
            iRelatedVideoService.LJJIL(mPayTag, compassInfo.getLabelV2());
            PayInfo payInfo = compassInfo.getPayInfo();
            if (payInfo != null && payInfo.payStatus && payInfo.expireTime > 0) {
                DuxTextView duxTextView3 = this.l;
                Context context2 = this.itemView.getContext();
                AhaUtil.Companion.getClass();
                Time time = Time.LIZ;
                long j = payInfo.expireTime * 1000;
                time.getClass();
                SimpleDateFormat format = Time.LIZIZ("yyyy-MM-dd HH:mm:ss");
                Intrinsics.checkNotNullParameter(format, "format");
                duxTextView3.setText(context2.getString(R.string.__res_0x7f117b97, format.format(new Date(j))));
                this.l.setVisibility(0);
            } else {
                this.l.setVisibility(8);
            }
        }
        this.a.getLifecycle().addObserver(this.n);
    }

    public final void k2(DuxTextView duxTextView, float f) {
        boolean zLIZ = LVTheaterTabLargeFontExp.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable big font:");
        sb.append(zLIZ);
        Log.i("CompassCollectViewHolder", StringBuilderCache.release(sb));
        if (zLIZ) {
            if (duxTextView != null) {
                duxTextView.setTextSize(2, f);
            }
        } else {
            if (duxTextView == null) {
                return;
            }
            duxTextView.setTextSize(0, C1621630sBy.LIZJ(f));
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0cpb] */
    public C1069720dpn(Fragment fragment, View view, Bundle bundle, C1031140cpZ c1031140cpZ) {
        super(view);
        this.a = fragment;
        this.b = bundle;
        this.c = c1031140cpZ;
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_j_res_0x7f0a7e9a);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xkx);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.th2);
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2f);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tje);
        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s6i);
        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h3c);
        this.n = new ByteXGenericLifecycleObserver() { // from class: X.0cpb
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    contextResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void contextResume() {
                this.a.Q1();
            }
        };
    }
}
