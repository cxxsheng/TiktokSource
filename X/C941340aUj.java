package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.lvideo.EntEntityBlockType;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder;
import com.ss.android.ugc.aweme.lvtheater.banner.LVTLiveReplayBannerViewHolder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941340aUj implements ILiveLVideoTheaterService {
    public static final C941340aUj LIZ = new C941340aUj();

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final HashMap<String, String> getLiveCommonMobParams(EntItemStruct entItemStruct) {
        return C941360aUl.LIZ(entItemStruct);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final boolean isLiveBeforeData(EntItemStruct entItemStruct) {
        EntWebcastInfo webcastSpInfo;
        EntWebcastInfo webcastSpInfo2;
        if (entItemStruct != null) {
            webcastSpInfo = entItemStruct.getWebcastSpInfo();
        } else {
            webcastSpInfo = null;
        }
        if (webcastSpInfo == null || (webcastSpInfo2 = entItemStruct.getWebcastSpInfo()) == null || !webcastSpInfo2.checkLiveNotStartStatus()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final boolean isLivePlayingData(EntItemStruct entItemStruct) {
        EntWebcastInfo webcastSpInfo;
        EntWebcastInfo webcastSpInfo2;
        if (entItemStruct != null) {
            webcastSpInfo = entItemStruct.getWebcastSpInfo();
        } else {
            webcastSpInfo = null;
        }
        if (webcastSpInfo == null || (webcastSpInfo2 = entItemStruct.getWebcastSpInfo()) == null || !webcastSpInfo2.checkLivePlayingStatus()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final boolean isLiveReplayData(EntItemStruct entItemStruct) {
        EntWebcastInfo webcastSpInfo;
        EntWebcastInfo webcastSpInfo2;
        if (entItemStruct != null) {
            webcastSpInfo = entItemStruct.getWebcastSpInfo();
        } else {
            webcastSpInfo = null;
        }
        if (webcastSpInfo == null || (webcastSpInfo2 = entItemStruct.getWebcastSpInfo()) == null || !webcastSpInfo2.checkLiveReplayStatus()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final boolean isLivePlayingData(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject != null) {
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("webcast_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv326", "islivpla2d", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (jSONObjectOptJSONObject != null) {
            try {
                if (jSONObjectOptJSONObject.optLong("live_status") == 2) {
                    try {
                        if (jSONObjectOptJSONObject.optJSONObject("room_raw_data") != null) {
                            return true;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lvt.lvt1", "chlivpla2sta", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lvt.lvt1", "chlivpla2sta", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final boolean isLiveReplayData(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject != null) {
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("webcast_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv326", "islivrep4d", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (jSONObjectOptJSONObject != null) {
            try {
                if (jSONObjectOptJSONObject.optLong("live_status") == 3) {
                    try {
                        if (jSONObjectOptJSONObject.optJSONObject("episode_raw_data") != null) {
                            return true;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lvt.lvt1", "chlivrep4sta", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lvt.lvt1", "chlivrep4sta", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final long getLiveSpuId(EntItemStruct entItemStruct) {
        Long appointmentId;
        Long ticketId;
        Episode replayEpisode;
        Room liveRoom;
        if (entItemStruct == null) {
            return 0L;
        }
        C941340aUj c941340aUj = LIZ;
        if (c941340aUj.isLivePlayingData(entItemStruct)) {
            EntWebcastInfo webcastSpInfo = entItemStruct.getWebcastSpInfo();
            if (webcastSpInfo == null || (liveRoom = webcastSpInfo.getLiveRoom()) == null) {
                return 0L;
            }
            return liveRoom.getId();
        }
        if (c941340aUj.isLiveReplayData(entItemStruct)) {
            EntWebcastInfo webcastSpInfo2 = entItemStruct.getWebcastSpInfo();
            if (webcastSpInfo2 == null || (replayEpisode = webcastSpInfo2.getReplayEpisode()) == null) {
                return 0L;
            }
            return replayEpisode.id;
        }
        if (!c941340aUj.isLiveBeforeData(entItemStruct)) {
            return 0L;
        }
        EntWebcastInfo webcastSpInfo3 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo3 != null && webcastSpInfo3.isPaidLive()) {
            EntWebcastInfo webcastSpInfo4 = entItemStruct.getWebcastSpInfo();
            if (webcastSpInfo4 == null || (ticketId = webcastSpInfo4.getTicketId()) == null) {
                return 0L;
            }
            return ticketId.longValue();
        }
        EntWebcastInfo webcastSpInfo5 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo5 == null || (appointmentId = webcastSpInfo5.getAppointmentId()) == null) {
            return 0L;
        }
        return appointmentId.longValue();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final C09L3 liveDynamicHolderFactory(final Fragment fragment, final HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new C09L3(fragment, extra) { // from class: X.09Hm
            public final Fragment LIZ;
            public final HashMap<String, String> LIZIZ;

            @Override // X.C09L3
            public final boolean LIZ(C09L5 card) {
                List<EntItemStruct> itemList;
                Intrinsics.checkNotNullParameter(card, "card");
                EntTheaterBlockStruct entTheaterBlockStructLIZJ = LIZJ(card);
                if (entTheaterBlockStructLIZJ == null) {
                    return false;
                }
                Integer blockType = entTheaterBlockStructLIZJ.getBlockType();
                int value = EntEntityBlockType.HOT_LIVE.getValue();
                if (blockType == null || blockType.intValue() != value || (itemList = entTheaterBlockStructLIZJ.getItemList()) == null || !(!itemList.isEmpty())) {
                    return false;
                }
                return true;
            }

            public final EntTheaterBlockStruct LIZJ(C09L5 c09l5) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                EntTheaterBlockStruct entTheaterBlockStruct;
                JSONObject jSONObject;
                try {
                    Gson gsonLIZ = C09E0.LIZ();
                    if (c09l5 != null && (jSONObject = c09l5.LIZJ) != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    entTheaterBlockStruct = (EntTheaterBlockStruct) gsonLIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EntTheaterBlockStruct.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv229.lvt7", "gblbea1bcard", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (entTheaterBlockStruct == null) {
                    return null;
                }
                return entTheaterBlockStruct;
            }

            @Override // X.C09L3
            public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d224d, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C941420aUr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZ = fragment;
                this.LIZIZ = extra;
            }

            @Override // X.C09L3
            public final void LIZIZ(C09L0 holder, C09L5 card, int i) {
                C941420aUr c941420aUr;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(card, "card");
                EntTheaterBlockStruct entTheaterBlockStructLIZJ = LIZJ(card);
                if (entTheaterBlockStructLIZJ != null && (holder instanceof C941420aUr) && (c941420aUr = (C941420aUr) holder) != null) {
                    c941420aUr.h2(entTheaterBlockStructLIZJ);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final InterfaceC2392009It liveHolderFactory(final Fragment fragment, final HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new InterfaceC2392009It(fragment, extra) { // from class: X.09Hl
            public final Fragment LIZ;
            public final HashMap<String, String> LIZIZ;

            @Override // X.InterfaceC2392009It
            public final LVCardSpanType LIZ() {
                return LVCardSpanType.FULL_SPAN;
            }

            @Override // X.InterfaceC2392009It
            public final boolean LIZIZ(InterfaceC2383809Fp blockBean) {
                List<EntItemStruct> itemList;
                Intrinsics.checkNotNullParameter(blockBean, "blockBean");
                if (!(blockBean instanceof EntTheaterBlockStruct)) {
                    return false;
                }
                EntTheaterBlockStruct entTheaterBlockStruct = (EntTheaterBlockStruct) blockBean;
                Integer blockType = entTheaterBlockStruct.getBlockType();
                int value = EntEntityBlockType.HOT_LIVE.getValue();
                if (blockType == null || blockType.intValue() != value || (itemList = entTheaterBlockStruct.getItemList()) == null || !(!itemList.isEmpty())) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC2392009It
            public final C09L0 createViewHolder(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d224d, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C941420aUr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZ = fragment;
                this.LIZIZ = extra;
            }

            @Override // X.InterfaceC2392009It
            public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
                C10CN c10cn2 = C10CN.LIZ;
                Intrinsics.checkNotNullParameter(parent, "parent");
                return null;
            }

            @Override // X.InterfaceC2392009It
            public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) {
                C941420aUr c941420aUr;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                EntTheaterBlockStruct entTheaterBlockStruct = null;
                if (holder instanceof C941420aUr) {
                    c941420aUr = (C941420aUr) holder;
                } else {
                    c941420aUr = null;
                }
                if (data instanceof EntTheaterBlockStruct) {
                    entTheaterBlockStruct = (EntTheaterBlockStruct) data;
                }
                if (c941420aUr != null && entTheaterBlockStruct != null) {
                    c941420aUr.h2(entTheaterBlockStruct);
                }
            }

            @Override // X.InterfaceC2392009It
            public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
                C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final void bindLiveBusinessHistoryTag(TextView view, EntItemStruct entItemStruct) {
        Triple triple;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(entItemStruct, "entItemStruct");
        int iLIZ = C941350aUk.LIZ(entItemStruct);
        if (iLIZ != 31 && iLIZ != 22) {
            if (iLIZ != 11 && iLIZ != 13) {
                if (iLIZ != 12 && iLIZ != 14) {
                    if (iLIZ == 23) {
                        triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "回放", Integer.valueOf(R.drawable.__res_0x7f08436d));
                    } else if (iLIZ == 21) {
                        triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "已购买", Integer.valueOf(R.drawable.__res_0x7f084368));
                    } else {
                        view.setVisibility(8);
                        return;
                    }
                } else {
                    triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "首播中", Integer.valueOf(R.drawable.__res_0x7f084363));
                }
            } else {
                triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "直播中", Integer.valueOf(R.drawable.__res_0x7f084365));
            }
        } else {
            triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#703A17")), "付费", Integer.valueOf(R.drawable.__res_0x7f08436a));
        }
        view.setVisibility(0);
        view.setTextColor(((Number) triple.getFirst()).intValue());
        view.setText((CharSequence) triple.getSecond());
        view.setBackgroundResource(((Number) triple.getThird()).intValue());
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final void enterLiveReplay(Context context, Episode episode, String enterFromMerge, String enterMethod, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LiveDistributeCardActionHandler.LIZJ(context, episode, enterFromMerge, enterMethod, map);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final void enterLiveRoom(Context context, Room room, String enterFromMerge, String enterMethod, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LiveDistributeCardActionHandler.LIZIZ(context, room, enterFromMerge, enterMethod, map);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final void enterLiveRoom(Context context, long j, String enterFromMerge, String enterMethod, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            lValueOf.longValue();
            C923160a1P c923160a1P = new C923160a1P(context, lValueOf.longValue());
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = enterFromMerge;
            abstractC922680a0d.LJFF = enterMethod;
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        bundle2.putString(entry.getKey(), entry.getValue());
                    }
                }
            }
            bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
            c923160a1P.LIZIZ.LJII = bundle;
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final void enterLiveReplay(Context context, long j, String enterFromMerge, String enterMethod, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null) {
            lValueOf.longValue();
            C937500aOX c937500aOX = new C937500aOX(context, lValueOf.longValue());
            c937500aOX.LIZLLL = Boolean.FALSE;
            Bundle bundle = new Bundle();
            bundle.putString("enter_from_merge", enterFromMerge);
            bundle.putString("enter_method", enterMethod);
            Bundle bundle2 = new Bundle();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        bundle2.putString(entry.getKey(), entry.getValue());
                    }
                }
            }
            bundle.putBundle("replay_log_params", bundle2);
            c937500aOX.LJFF = bundle;
            C620150ODy.LIZ.LJIIIIZZ(c937500aOX, bundle);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final BannerViewHolder newTheaterLiveBannerVH(ViewGroup viewGroup, Fragment fragment, InterfaceC525460KcP muteStatus, InterfaceC941450aUu bannerVM, InterfaceC941460aUv dataVM, boolean z, HashMap<String, String> logParams) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(muteStatus, "muteStatus");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d224b, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new LVTLivePlayingBannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, muteStatus, bannerVM, dataVM, z, logParams);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveLVideoTheaterService
    public final BannerViewHolder newTheaterRecordBannerVH(ViewGroup viewGroup, Fragment fragment, InterfaceC525460KcP muteStatus, InterfaceC941450aUu bannerVM, InterfaceC941460aUv dataVM, boolean z, HashMap<String, String> logParams) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(muteStatus, "muteStatus");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d224c, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new LVTLiveReplayBannerViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, muteStatus, bannerVM, dataVM, z, logParams);
    }
}
