package X;

import Y.AObjectS164S0100000_26;
import Y.AObserverS249S0100000_19;
import android.media.AudioTrack;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.storage.utils.IUserDomainNativeStorage;
import com.mammon.speechsdk.SAMICore;
import com.mammon.speechsdk.enums.SAMICoreDataType;
import com.mammon.speechsdk.enums.SAMICorePropertyId;
import com.mammon.speechsdk.structures.SAMICoreProperty;
import com.mammon.speechsdk.structures.SAMICoreTtsContextCreateParameter;
import com.mammon.speechsdk.structures.SAMICoreVoiceAssistantPropertyParameter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.EndStatus;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.SAMICoreVoiceAssistant;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.tts.SearchAiTTS$updateVoiceBroadcastState$1;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceSearchPlayCancelEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceSearchPlayEndEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceSearchPlayEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206640hOd implements InterfaceC1206760hOp, InterfaceC1207070hPK, InterfaceC1204520hLD {
    public final FragmentActivity a;
    public final C1206620hOb b;
    public final ImageView c;
    public Fragment d;
    public final Lazy e;
    public final Lazy f;
    public final SAMICoreVoiceAssistant g;
    public final C1206630hOc h;
    public final C1206650hOe i;
    public String j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3069m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final List<StateType> r;
    public final Map<StateType, InterfaceC1206770hOq> s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f3070t;
    public boolean u;
    public final AObserverS249S0100000_19 v;

    @Override // X.InterfaceC1204520hLD
    public final boolean LIZLLL() {
        return this.k;
    }

    @Override // X.InterfaceC1204520hLD
    public final String LJ() {
        return this.b.LIZLLL;
    }

    @Override // X.InterfaceC1204520hLD
    public final C1210540hUv LJFF() {
        return LJIIJJI();
    }

    public final C1200530hEm LJIIJ() {
        return C895680YyB.LIZ(this.a);
    }

    @Override // X.InterfaceC1204520hLD
    public final void onPause() {
        LIZIZ(PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_ACTIVITY_STOP);
    }

    public final C1210540hUv LJIIJJI() {
        return (C1210540hUv) this.f.getValue();
    }

    public final AiTTSViewModel LJIIL() {
        return (AiTTSViewModel) this.l.getValue();
    }

    public final boolean LJIILIIL() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final C0Z4V LJIIIZ() {
        C0Z4V c0z4vLIZ;
        Fragment fragment = this.d;
        if (fragment == null || (c0z4vLIZ = C0Z4X.LIZ(fragment)) == null) {
            return C0Z4X.LIZIZ(this.a);
        }
        return c0z4vLIZ;
    }

    public final InterfaceC1206880hP1 LJIIIIZZ() {
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        try {
            C0Z4V c0z4vLJIIIZ = LJIIIZ();
            if (c0z4vLJIIIZ != null && (c1205140hMD = c0z4vLJIIIZ.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
                return (InterfaceC1206880hP1) interfaceC891850Ys0LJIILIIL.LLZLI(InterfaceC1206880hP1.class);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.sea354", "gaicha3sta1pro8", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1204520hLD
    public final void onResume() throws IllegalStateException {
        NextLiveData<Boolean> nextLiveDataYk1;
        Boolean value;
        AiTTSViewModel aiTTSViewModelLJIIL = LJIIL();
        if (aiTTSViewModelLJIIL != null && (nextLiveDataYk1 = aiTTSViewModelLJIIL.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null && value.booleanValue()) {
            LJIIJJI().LIZJ();
        }
    }

    @Override // X.InterfaceC1204520hLD
    public final void LIZJ() {
        NextLiveData<C1200890hFM> nextLiveData;
        C1205140hMD c1205140hMD;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        C1205140hMD c1205140hMD2;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL2;
        C0Z4V c0z4vLJIIIZ;
        C1205140hMD c1205140hMD3;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL3;
        if (this.b.LIZ && (c0z4vLJIIIZ = LJIIIZ()) != null && (c1205140hMD3 = c0z4vLJIIIZ.b) != null && (interfaceC1197140h9JLJIILL3 = c1205140hMD3.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL3.G(this.a, new AObjectS164S0100000_26(this, 106));
        }
        C0Z4V c0z4vLJIIIZ2 = LJIIIZ();
        if (c0z4vLJIIIZ2 != null && (c1205140hMD2 = c0z4vLJIIIZ2.b) != null && (interfaceC1197140h9JLJIILL2 = c1205140hMD2.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL2.LJJIIZI(this.a, new AObjectS164S0100000_26(this, 107));
        }
        C0Z4V c0z4vLJIIIZ3 = LJIIIZ();
        if (c0z4vLJIIIZ3 != null && (c1205140hMD = c0z4vLJIIIZ3.b) != null && (interfaceC1197140h9JLJIILL = c1205140hMD.LJIILL()) != null) {
            interfaceC1197140h9JLJIILL.LLJJJ(this.a, new AObjectS164S0100000_26(this, 108));
        }
        C1203130hIy c1203130hIy = (C1203130hIy) this.n.getValue();
        if (c1203130hIy != null && (nextLiveData = c1203130hIy.a) != null) {
            nextLiveData.observe(this.a, this.v);
        }
        InterfaceC1206880hP1 interfaceC1206880hP1LJIIIIZZ = LJIIIIZZ();
        if (interfaceC1206880hP1LJIIIIZZ != null) {
            interfaceC1206880hP1LJIIIIZZ.LJIJJLI(this.r, this);
        }
    }

    @Override // X.InterfaceC1204520hLD
    public final boolean LJI() {
        boolean zBooleanValue;
        Boolean boolValueOf;
        InterfaceC1202680hIF interfaceC1202680hIFYk1;
        InterfaceC1203970hKK interfaceC1203970hKKLIZLLL;
        NextLiveData<Boolean> nextLiveDataYk1;
        Boolean value;
        AiTTSViewModel aiTTSViewModelLJIIL = LJIIL();
        if (aiTTSViewModelLJIIL != null && (nextLiveDataYk1 = aiTTSViewModelLJIIL.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(this.a);
        if (searchAiViewModelLIZ != null && (interfaceC1202680hIFYk1 = searchAiViewModelLIZ.Yk1()) != null && (interfaceC1203970hKKLIZLLL = interfaceC1202680hIFYk1.LIZLLL()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC1203970hKKLIZLLL.z());
        } else {
            boolValueOf = null;
        }
        if (!zBooleanValue || LJIILIIL() || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1204520hLD
    public final void onDestroy() throws IllegalStateException {
        NextLiveData<C1200890hFM> nextLiveData;
        if (this.u) {
            return;
        }
        ((C1210520hUt) this.q.getValue()).LIZ(this.a);
        C1210540hUv c1210540hUvLJIIJJI = LJIIJJI();
        c1210540hUvLJIIJJI.LJ();
        AudioTrack audioTrack = c1210540hUvLJIIJJI.LIZ;
        if (audioTrack == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTrack");
            audioTrack = null;
        }
        audioTrack.release();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c1210540hUvLJIIJJI.LJ;
        if (pthreadHandlerThreadV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handlerThread");
            pthreadHandlerThreadV2 = null;
        }
        pthreadHandlerThreadV2.quit();
        c1210540hUvLJIIJJI.LJI = null;
        this.g.LIZJ(!SearchIterationCodeSettings.LIZIZ("fix_search_ai_sami_destroy_handle_anr"));
        EventCenter.unregisterJsEventSubscriber("search_ai_audio_sdk_change_status", this.h);
        EventCenter.unregisterJsEventSubscriber("search_ai_audio_sdk_interrupted", this.i);
        try {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.a, (C1210080hUB) this.e.getValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.sea354", "odes", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere("isInitReady: " + this.f3070t + ", isDestroyed: " + this.u + ' ' + e.getMessage());
        }
        C1203130hIy c1203130hIy = (C1203130hIy) this.n.getValue();
        if (c1203130hIy != null && (nextLiveData = c1203130hIy.a) != null) {
            nextLiveData.removeObserver(this.v);
        }
        this.u = true;
    }

    @Override // X.InterfaceC1206760hOp
    public final void LIZ(EndStatus endStatus) {
        Intrinsics.checkNotNullParameter(endStatus, "endStatus");
        if (endStatus == EndStatus.END_NORMAL) {
            LIZIZ(PlayingStatusStopEvent.Code.STOP_NORMAL);
        } else {
            if (endStatus != EndStatus.END_NETWORK_ERROR) {
                return;
            }
            DuxToast.showText(this.a, "当前网络异常，播报停止", 0);
            LIZIZ(PlayingStatusStopEvent.Code.STOP_INTERRUPT_BY_NETWORK_ERROR);
        }
    }

    @Override // X.InterfaceC1204520hLD
    public final void LIZIZ(PlayingStatusStopEvent.Code code) {
        String str;
        SearchAiVoiceSearchPlayEvent searchAiVoiceSearchPlayEvent;
        Intrinsics.checkNotNullParameter(code, "code");
        this.g.LIZ();
        LJIIJJI().LJ();
        PlayingStatusStopEvent playingStatusStopEvent = new PlayingStatusStopEvent(code, MapsKt__MapsKt.emptyMap());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", playingStatusStopEvent.LIZ.getValue());
        jSONObject.put("code", playingStatusStopEvent.LIZIZ.getValue());
        jSONObject.put("message", playingStatusStopEvent.LIZIZ.name());
        Map<String, String> map = playingStatusStopEvent.LIZJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    Result.m1866constructorimpl(jSONObject.putOpt(entry.getKey(), entry.getValue()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cat.ut.CommonUtilsKt", "appendMap", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        EventCenter.enqueueEvent(new Event("search_ai_audio_sdk_playing_status", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        EventBusWrapper.postUseMainThread(playingStatusStopEvent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("发送PlayingStatusStopEvent，code:");
        sb.append(code);
        sb.append(", lastTaskId:");
        AiTTSViewModel aiTTSViewModelLJIIL = LJIIL();
        if (aiTTSViewModelLJIIL != null) {
            str = aiTTSViewModelLJIIL.b;
        } else {
            str = null;
        }
        sb.append(str);
        C1200500hEj.LIZIZ("SearchAiTTS", StringBuilderCache.release(sb));
        ThreadExtensionKt.postOnUiThread(new SearchAiTTS$updateVoiceBroadcastState$1(this, false, null, code));
        AiTTSViewModel aiTTSViewModelLJIIL2 = LJIIL();
        if (aiTTSViewModelLJIIL2 != null && aiTTSViewModelLJIIL2.c != null) {
            AiTTSViewModel aiTTSViewModelLJIIL3 = LJIIL();
            if (aiTTSViewModelLJIIL3 != null && (searchAiVoiceSearchPlayEvent = aiTTSViewModelLJIIL3.c) != null) {
                int i = C1206660hOf.LIZ[code.ordinal()];
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        SearchAiVoiceSearchPlayCancelEvent searchAiVoiceSearchPlayCancelEventLJLJLJ = searchAiVoiceSearchPlayEvent.LJLJLJ();
                        searchAiVoiceSearchPlayCancelEventLJLJLJ.LJJI("cancel_reason", "system_interrupt");
                        searchAiVoiceSearchPlayCancelEventLJLJLJ.LJJJLIIL(System.currentTimeMillis() - searchAiVoiceSearchPlayEvent.LJJIFFI);
                        searchAiVoiceSearchPlayCancelEventLJLJLJ.post();
                    } else {
                        SearchAiVoiceSearchPlayCancelEvent searchAiVoiceSearchPlayCancelEventLJLJLJ2 = searchAiVoiceSearchPlayEvent.LJLJLJ();
                        searchAiVoiceSearchPlayCancelEventLJLJLJ2.LJJI("cancel_reason", "user_click");
                        searchAiVoiceSearchPlayCancelEventLJLJLJ2.LJJJLIIL(System.currentTimeMillis() - searchAiVoiceSearchPlayEvent.LJJIFFI);
                        searchAiVoiceSearchPlayCancelEventLJLJLJ2.post();
                    }
                } else {
                    SearchAiVoiceSearchPlayEndEvent searchAiVoiceSearchPlayEndEvent = new SearchAiVoiceSearchPlayEndEvent();
                    searchAiVoiceSearchPlayEndEvent.LJJIJIIJI((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("enter_from"));
                    searchAiVoiceSearchPlayEndEvent.LJJJLZIJ((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("enter_method"));
                    searchAiVoiceSearchPlayEndEvent.LJJJLL((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("enter_from_second"));
                    searchAiVoiceSearchPlayEndEvent.LJJIJIL((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("group_id"));
                    searchAiVoiceSearchPlayEndEvent.LJJZ((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("search_keyword"));
                    searchAiVoiceSearchPlayEndEvent.LJJLL((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("search_id"));
                    searchAiVoiceSearchPlayEndEvent.LJJI("search_session_id", (String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("search_session_id"));
                    Intrinsics.checkNotNull(searchAiVoiceSearchPlayEndEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceEvent");
                    searchAiVoiceSearchPlayEndEvent.LJLJL((String) ((HashMap) searchAiVoiceSearchPlayEvent.LJIILIIL).get("voice_scene"));
                    searchAiVoiceSearchPlayEndEvent.LJJJLIIL(System.currentTimeMillis() - searchAiVoiceSearchPlayEvent.LJJIFFI);
                    searchAiVoiceSearchPlayEndEvent.post();
                }
            }
            AiTTSViewModel aiTTSViewModelLJIIL4 = LJIIL();
            if (aiTTSViewModelLJIIL4 != null) {
                aiTTSViewModelLJIIL4.c = null;
            }
        }
        this.k = false;
    }

    @Override // X.InterfaceC1207070hPK
    public final void LJLIIIL(StateType stateType, Object obj) {
        Intrinsics.checkNotNullParameter(stateType, "stateType");
        InterfaceC1206770hOq interfaceC1206770hOq = this.s.get(stateType);
        if (interfaceC1206770hOq != null) {
            interfaceC1206770hOq.LIZ(obj);
        }
    }

    @Override // X.InterfaceC1204520hLD
    public final void LJII(Map<String, String> extMap, Map<String, ? extends Object> map) {
        Object third;
        Map map2;
        Object obj;
        String str;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String enterFrom;
        String enterMethod;
        String enterFromSecond;
        String groupId;
        String str2;
        Object obj2;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        C1197360h9f c1197360h9f;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams4;
        Intrinsics.checkNotNullParameter(extMap, "extMap");
        this.g.LIZ();
        C1210540hUv c1210540hUvLJIIJJI = LJIIJJI();
        c1210540hUvLJIIJJI.LJ();
        c1210540hUvLJIIJJI.LIZJ();
        IUserDomainNativeStorage iUserDomainNativeStorage = (IUserDomainNativeStorage) this.o.getValue();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        String str3 = "";
        Triple<Boolean, Boolean, Object> userDomainStorageItem = iUserDomainNativeStorage.getUserDomainStorageItem(curUserId, "search_ai_settings", "x.getUserDomainStorageItem", "");
        String string7 = null;
        if (userDomainStorageItem != null) {
            third = userDomainStorageItem.getThird();
        } else {
            third = null;
        }
        if (third instanceof Map) {
            map2 = (Map) third;
        } else {
            map2 = null;
        }
        if (map2 != null) {
            obj = map2.get("speaker");
        } else {
            obj = null;
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "zh_female_nuanxinfeifei_moon_bigtts";
        }
        String string8 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
        AiTTSViewModel aiTTSViewModelLJIIL = LJIIL();
        if (aiTTSViewModelLJIIL != null) {
            aiTTSViewModelLJIIL.b = string8;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("准备开始播报，生成的taskId:");
        sb.append(string8);
        sb.append(", extMap:");
        sb.append(extMap);
        sb.append(", speaker:");
        sb.append(str);
        C1200500hEj.LIZIZ("SearchAiTTS", StringBuilderCache.release(sb));
        SAMICoreVoiceAssistant sAMICoreVoiceAssistant = this.g;
        sAMICoreVoiceAssistant.getClass();
        if (sAMICoreVoiceAssistant.LJFF) {
            sAMICoreVoiceAssistant.LIZJ(false);
            sAMICoreVoiceAssistant.LIZIZ();
            sAMICoreVoiceAssistant.LJFF = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VoiceAssistant");
            sb2.append(" 执行断网重连逻辑 记录的taskId:");
            sb2.append(sAMICoreVoiceAssistant.LIZLLL);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb2));
        }
        SAMICoreTtsContextCreateParameter sAMICoreTtsContextCreateParameter = new SAMICoreTtsContextCreateParameter();
        sAMICoreTtsContextCreateParameter.speaker = str;
        sAMICoreTtsContextCreateParameter.sampleRate = 16000;
        sAMICoreTtsContextCreateParameter.format = "pcm";
        HashMap map3 = new HashMap();
        map3.put("disable_markdown_filter", Boolean.TRUE);
        sAMICoreTtsContextCreateParameter.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map3));
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        sAMICoreProperty.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Set_Tts_Param;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_WebSocket_Tts_Context_Param;
        sAMICoreProperty.dataObjectArray = new SAMICoreTtsContextCreateParameter[]{sAMICoreTtsContextCreateParameter};
        sAMICoreProperty.dataArrayLen = 1;
        SAMICore sAMICore = sAMICoreVoiceAssistant.LIZIZ;
        SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant;
        int iSAMICoreSetProperty = sAMICore.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("VoiceAssistant");
        sb3.append(" setTTSParamsProperty");
        C1200500hEj.LIZ(StringBuilderCache.release(sb3));
        if (iSAMICoreSetProperty != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("VoiceAssistant");
            sb4.append(" set tts param failed ret:");
            sb4.append(iSAMICoreSetProperty);
            sb4.append(" speaker:");
            sb4.append(str);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb4));
        }
        SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter = new SAMICoreVoiceAssistantPropertyParameter();
        sAMICoreVoiceAssistant.LIZJ = string8;
        sAMICoreVoiceAssistant.LIZLLL = string8;
        sAMICoreVoiceAssistantPropertyParameter.taskId = string8;
        sAMICoreVoiceAssistantPropertyParameter.enableAudioInput = false;
        sAMICoreVoiceAssistantPropertyParameter.enableTextReading = true;
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap(extMap);
        map5.put("speaker", str);
        map4.put("uid", AccountProxyService.userService().getCurUserId());
        map4.put(MiPushMessage.KEY_EXTRA, map5);
        map4.put("message_id", "0");
        map4.put("conversession_id", "0");
        JSONObject jSONObject = new JSONObject(map4);
        sAMICoreVoiceAssistant.LJ = jSONObject;
        sAMICoreVoiceAssistantPropertyParameter.chat = String.valueOf(jSONObject);
        SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
        sAMICoreProperty2.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Session;
        SAMICoreDataType sAMICoreDataType = SAMICoreDataType.SAMICoreDataType_Voice_Assistant_Property_Param;
        sAMICoreProperty2.type = sAMICoreDataType;
        sAMICoreProperty2.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter};
        sAMICoreProperty2.dataArrayLen = 1;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("VoiceAssistant");
        sb5.append(" StartSession taskId:");
        sb5.append(string8);
        sb5.append(" chatJson:");
        sb5.append(sAMICoreVoiceAssistant.LJ);
        C1200500hEj.LIZ(StringBuilderCache.release(sb5));
        int iSAMICoreSetProperty2 = sAMICoreVoiceAssistant.LIZIZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty2);
        if (iSAMICoreSetProperty2 != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("VoiceAssistant");
            sb6.append(" send StartSession failed ret:");
            sb6.append(iSAMICoreSetProperty2);
            sb6.append(" taskId:");
            sb6.append(string8);
            sb6.append(" chatJson:");
            sb6.append(sAMICoreVoiceAssistant.LJ);
            C1200500hEj.LIZLLL(StringBuilderCache.release(sb6));
        } else {
            SAMICoreVoiceAssistantPropertyParameter sAMICoreVoiceAssistantPropertyParameter2 = new SAMICoreVoiceAssistantPropertyParameter();
            sAMICoreVoiceAssistantPropertyParameter2.taskId = sAMICoreVoiceAssistant.LIZJ;
            sAMICoreVoiceAssistantPropertyParameter2.chat = String.valueOf(sAMICoreVoiceAssistant.LJ);
            SAMICoreProperty sAMICoreProperty3 = new SAMICoreProperty();
            sAMICoreProperty3.id = SAMICorePropertyId.SAMICorePropertyId_Voice_Assistant_Start_Tts;
            sAMICoreProperty3.type = sAMICoreDataType;
            sAMICoreProperty3.dataObjectArray = new SAMICoreVoiceAssistantPropertyParameter[]{sAMICoreVoiceAssistantPropertyParameter2};
            sAMICoreProperty3.dataArrayLen = 1;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("VoiceAssistant");
            sb7.append(" StartTTS currentTaskId:");
            sb7.append(sAMICoreVoiceAssistant.LIZJ);
            sb7.append(" chatJson:");
            sb7.append(sAMICoreVoiceAssistant.LJ);
            C1200500hEj.LIZ(StringBuilderCache.release(sb7));
            int iSAMICoreSetProperty3 = sAMICoreVoiceAssistant.LIZIZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty3);
            if (iSAMICoreSetProperty3 != 0) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("VoiceAssistant");
                sb8.append(" startTTS failed ret:");
                sb8.append(iSAMICoreSetProperty3);
                sb8.append(" 记录的taskId:");
                sb8.append(sAMICoreVoiceAssistant.LIZLLL);
                C1200500hEj.LIZLLL(StringBuilderCache.release(sb8));
            }
        }
        ((C1210520hUt) this.q.getValue()).LIZIZ(this.a);
        this.k = true;
        ThreadExtensionKt.postOnUiThread(new SearchAiTTS$updateVoiceBroadcastState$1(this, true, extMap.get("search_id"), null));
        String str4 = extMap.get("search_id");
        if (str4 == null) {
            str4 = "";
        }
        SearchAiVoiceSearchPlayEvent searchAiVoiceSearchPlayEvent = new SearchAiVoiceSearchPlayEvent();
        AiTTSViewModel aiTTSViewModelLJIIL2 = LJIIL();
        if (aiTTSViewModelLJIIL2 != null) {
            aiTTSViewModelLJIIL2.c = searchAiVoiceSearchPlayEvent;
        }
        if (this.b.LIZIZ == AiContainerScene.MAIN_BOT) {
            C1200530hEm c1200530hEmLJIIJ = LJIIJ();
            if (c1200530hEmLJIIJ != null && (c1202560hI3Yk14 = c1200530hEmLJIIJ.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk14.LIZ) != null) {
                enterFrom = enterMobParams4.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchAiVoiceSearchPlayEvent.LJJIJIIJI(enterFrom);
            C1200530hEm c1200530hEmLJIIJ2 = LJIIJ();
            if (c1200530hEmLJIIJ2 != null && (c1202560hI3Yk13 = c1200530hEmLJIIJ2.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk13.LIZ) != null) {
                enterMethod = enterMobParams3.getEnterMethod();
            } else {
                enterMethod = null;
            }
            searchAiVoiceSearchPlayEvent.LJJJLZIJ(enterMethod);
            C1200530hEm c1200530hEmLJIIJ3 = LJIIJ();
            if (c1200530hEmLJIIJ3 != null && (c1202560hI3Yk12 = c1200530hEmLJIIJ3.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                enterFromSecond = enterMobParams2.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchAiVoiceSearchPlayEvent.LJJJLL(enterFromSecond);
            C1200530hEm c1200530hEmLJIIJ4 = LJIIJ();
            if (c1200530hEmLJIIJ4 != null && (c1202560hI3Yk1 = c1200530hEmLJIIJ4.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                groupId = enterMobParams.getGroupId();
            } else {
                groupId = null;
            }
            searchAiVoiceSearchPlayEvent.LJJIJIL(groupId);
            C0Z4V c0z4vLJIIIZ = LJIIIZ();
            if (c0z4vLJIIIZ != null && (c1205140hMD = c0z4vLJIIIZ.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(str4, true)) != null && (c1197360h9f = aiCardClientDataHolderLLLLLJIL.b) != null) {
                str2 = c1197360h9f.LJIILJJIL;
            } else {
                str2 = null;
            }
            searchAiVoiceSearchPlayEvent.LJJZ(str2);
            searchAiVoiceSearchPlayEvent.LJJLL(str4);
            if (map != null && (obj2 = map.get("voice_scene")) != null) {
                string7 = obj2.toString();
            }
            searchAiVoiceSearchPlayEvent.LJLJL(string7);
        } else if (map != null) {
            Object obj3 = map.get("enter_from");
            if (obj3 != null) {
                string = obj3.toString();
            } else {
                string = null;
            }
            searchAiVoiceSearchPlayEvent.LJJIJIIJI(string);
            Object obj4 = map.get("enter_method");
            if (obj4 != null) {
                string2 = obj4.toString();
            } else {
                string2 = null;
            }
            searchAiVoiceSearchPlayEvent.LJJJLZIJ(string2);
            Object obj5 = map.get("enter_from_second");
            if (obj5 != null) {
                string3 = obj5.toString();
            } else {
                string3 = null;
            }
            searchAiVoiceSearchPlayEvent.LJJJLL(string3);
            Object obj6 = map.get("search_keyword");
            if (obj6 != null) {
                string4 = obj6.toString();
            } else {
                string4 = null;
            }
            searchAiVoiceSearchPlayEvent.LJJZ(string4);
            Object obj7 = map.get("search_id");
            if (obj7 != null) {
                string5 = obj7.toString();
            } else {
                string5 = null;
            }
            searchAiVoiceSearchPlayEvent.LJJLL(string5);
            Object obj8 = map.get("group_id");
            if (obj8 != null) {
                string6 = obj8.toString();
            } else {
                string6 = null;
            }
            searchAiVoiceSearchPlayEvent.LJJIJIL(string6);
            Object obj9 = map.get("voice_scene");
            if (obj9 != null) {
                string7 = obj9.toString();
            }
            searchAiVoiceSearchPlayEvent.LJLJL(string7);
        }
        searchAiVoiceSearchPlayEvent.LJJI("search_session_id", C1IUN.LIZJ.getSearchSessionId());
        Intrinsics.checkNotNull(searchAiVoiceSearchPlayEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiVoiceEvent");
        searchAiVoiceSearchPlayEvent.post();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_from_na", true);
            jSONObject2.put("status", 1);
            String str5 = extMap.get("search_id");
            if (str5 != null) {
                str3 = str5;
            }
            jSONObject2.put("search_id", str3);
            EventCenter.enqueueEvent(new Event("search_ai_audio_sdk_change_status", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject2)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.tts1.sea354", "prepareStartTTS", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0284 A[PHI: r1
      0x0284: PHI (r1v16 java.lang.String) = (r1v15 java.lang.String), (r1v19 java.lang.String) binds: [B:79:0x0281, B:75:0x026a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0hOc, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0hOe, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1206640hOd(androidx.fragment.app.FragmentActivity r21, X.C1206620hOb r22, android.widget.ImageView r23, androidx.fragment.app.Fragment r24, int r25) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1206640hOd.<init>(androidx.fragment.app.FragmentActivity, X.0hOb, android.widget.ImageView, androidx.fragment.app.Fragment, int):void");
    }
}
