package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683090tn6 extends AbstractC2339021GaP {
    public final InterfaceC1683130tnA LIZ;
    public FrameLayout LIZIZ;
    public C1683080tn5 LIZJ;
    public final C1683100tn7 LIZLLL;

    @Override // X.AbstractC2339021GaP
    public final View LIZJ() {
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerView");
            return null;
        }
        return frameLayout;
    }

    @Override // X.AbstractC2339021GaP
    public final void LIZ() throws JSONException {
        ALog.d("MixRenderVideoPlugin", "video_plugin destroy");
        C1683080tn5 c1683080tn5 = this.LIZJ;
        C1683080tn5 c1683080tn52 = null;
        if (c1683080tn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
            c1683080tn5 = null;
        }
        c1683080tn5.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player onDestroy ");
        sb.append(c1683080tn5);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        String cacheKey = c1683080tn5.getContainerCacheKey();
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("data_manager clear aweme for key=");
        sb2.append(cacheKey);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb2));
        C1219530hjQ c1219530hjQ = C1219520hjP.LIZ;
        ((HashMap) c1219530hjQ.LIZ).remove(cacheKey);
        int i = c1683080tn5.g;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("data_manager remove player view for key=");
        sb3.append(cacheKey);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb3));
        Map<String, C1683080tn5> map = c1219530hjQ.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(cacheKey);
        sb4.append('_');
        sb4.append(i);
        ((HashMap) map).remove(StringBuilderCache.release(sb4));
        AbstractSequentialList abstractSequentialList = (AbstractSequentialList) ((HashMap) c1219530hjQ.LIZJ).remove(cacheKey);
        if (abstractSequentialList != null) {
            Iterator it = abstractSequentialList.iterator();
            while (it.hasNext()) {
                ((ISimPlayer) it.next()).release();
            }
        }
        C09DR c09dr = c1683080tn5.b;
        if (c09dr != null) {
            c09dr.stop();
        }
        C09DR c09dr2 = c1683080tn5.b;
        if (c09dr2 != null) {
            c09dr2.LJJIIZ();
        }
        C09DR c09dr3 = c1683080tn5.b;
        if (c09dr3 != null) {
            c09dr3.LLJIJIL(c1683080tn5);
        }
        c1683080tn5.c = null;
        c1683080tn5.a.unbind(DVideoContainerModule.class);
        C1683080tn5 c1683080tn53 = this.LIZJ;
        if (c1683080tn53 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
        } else {
            c1683080tn52 = c1683080tn53;
        }
        C1683100tn7 callback = this.LIZLLL;
        c1683080tn52.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) c1683080tn52.r).remove(callback);
    }

    public final void LIZLLL(JSONObject jSONObject) {
        Long lValueOf;
        C1689470txO videoInfo;
        C09DR c09dr;
        DPlayerState playerState;
        Iterator<String> itKeys;
        if (jSONObject != null) {
            if (jSONObject.has("usePreCachePlayer")) {
                C1683080tn5 c1683080tn5 = this.LIZJ;
                if (c1683080tn5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn5 = null;
                }
                c1683080tn5.setUsePreCachePlayer(jSONObject.optBoolean("usePreCachePlayer"));
            }
            if (jSONObject.has("objectFit")) {
                C1683080tn5 c1683080tn52 = this.LIZJ;
                if (c1683080tn52 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn52 = null;
                }
                String strOptString = jSONObject.optString("objectFit");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                c1683080tn52.setObjectFit(strOptString);
            }
            if (jSONObject.has("initialTime")) {
                C1683080tn5 c1683080tn53 = this.LIZJ;
                if (c1683080tn53 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn53 = null;
                }
                c1683080tn53.setInitTime(jSONObject.optInt("initialTime"));
            }
            if (jSONObject.has("cacheKey")) {
                C1683080tn5 c1683080tn54 = this.LIZJ;
                if (c1683080tn54 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn54 = null;
                }
                String strOptString2 = jSONObject.optString("cacheKey");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                c1683080tn54.setCacheKey(strOptString2);
            }
            if (jSONObject.has("containerId")) {
                C1683080tn5 c1683080tn55 = this.LIZJ;
                if (c1683080tn55 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn55 = null;
                }
                String strOptString3 = jSONObject.optString("containerId");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                c1683080tn55.setContainerId(strOptString3);
            }
            if (jSONObject.has("index")) {
                C1683080tn5 c1683080tn56 = this.LIZJ;
                if (c1683080tn56 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn56 = null;
                }
                c1683080tn56.setAwemeIndex(jSONObject.optInt("index", -1));
            }
            if (jSONObject.has("logExtra")) {
                HashMap<String, Object> map = new HashMap<>();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("logExtra");
                if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt == null) {
                            objOpt = "";
                        }
                        map.put(next, objOpt);
                    }
                }
                C1683080tn5 c1683080tn57 = this.LIZJ;
                if (c1683080tn57 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn57 = null;
                }
                c1683080tn57.setLogExtra(map);
            }
            if (jSONObject.has("poster")) {
                C1683080tn5 c1683080tn58 = this.LIZJ;
                if (c1683080tn58 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn58 = null;
                }
                c1683080tn58.setPoster(jSONObject.optString("poster"));
            }
            if (jSONObject.has("loop")) {
                C1683080tn5 c1683080tn59 = this.LIZJ;
                if (c1683080tn59 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn59 = null;
                }
                c1683080tn59.setLoop(jSONObject.optBoolean("loop", false));
            }
            if (jSONObject.has("muted")) {
                C1683080tn5 c1683080tn510 = this.LIZJ;
                if (c1683080tn510 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn510 = null;
                }
                c1683080tn510.setMute(jSONObject.optBoolean("muted", false));
            }
            if (jSONObject.has("play")) {
                if (jSONObject.optBoolean("play", true)) {
                    C1683080tn5 c1683080tn511 = this.LIZJ;
                    if (c1683080tn511 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                        c1683080tn511 = null;
                    }
                    c1683080tn511.LJ();
                } else {
                    C1683080tn5 c1683080tn512 = this.LIZJ;
                    if (c1683080tn512 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                        c1683080tn512 = null;
                    }
                    c1683080tn512.LIZJ();
                }
            }
            if (jSONObject.has("pause")) {
                C1683080tn5 c1683080tn513 = this.LIZJ;
                if (c1683080tn513 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn513 = null;
                }
                c1683080tn513.LIZJ();
            }
            if (jSONObject.has("stop")) {
                C1683080tn5 c1683080tn514 = this.LIZJ;
                if (c1683080tn514 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn514 = null;
                }
                c1683080tn514.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video_player stop ");
                sb.append(c1683080tn514);
                ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
                C09DR c09dr2 = c1683080tn514.b;
                if (c09dr2 != null) {
                    c09dr2.pause();
                }
                C09DR c09dr3 = c1683080tn514.b;
                if (c09dr3 != null) {
                    c09dr3.seek(0.0f);
                }
            }
            if (jSONObject.has("preRender")) {
                C1683080tn5 c1683080tn515 = this.LIZJ;
                if (c1683080tn515 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                    c1683080tn515 = null;
                }
                c1683080tn515.LJFF();
            }
            if (jSONObject.has("seek")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("seek");
                if (jSONObjectOptJSONObject2 != null) {
                    lValueOf = Long.valueOf(jSONObjectOptJSONObject2.optLong("position", -1L));
                    if (lValueOf != null && lValueOf.longValue() >= 0) {
                        C1683080tn5 c1683080tn516 = this.LIZJ;
                        if (c1683080tn516 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
                            c1683080tn516 = null;
                        }
                        long jLongValue = lValueOf.longValue();
                        boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("play", true);
                        c1683080tn516.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("video_player seek(");
                        sb2.append(jLongValue);
                        sb2.append(' ');
                        sb2.append(zOptBoolean);
                        sb2.append(") ");
                        sb2.append(c1683080tn516);
                        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb2));
                        C09DR c09dr4 = c1683080tn516.b;
                        if (c09dr4 != null && (videoInfo = c09dr4.getVideoInfo()) != null) {
                            long duration = videoInfo.getDuration();
                            C09DR c09dr5 = c1683080tn516.b;
                            if (c09dr5 != null) {
                                c09dr5.seek((jLongValue / duration) * 100);
                            }
                            if (zOptBoolean && (c09dr = c1683080tn516.b) != null && (playerState = c09dr.getPlayerState()) != null) {
                                int i = C1683060tn3.LIZ[playerState.ordinal()];
                                if (i != 1) {
                                    if (i == 3) {
                                        c1683080tn516.LJ();
                                        return;
                                    }
                                    return;
                                } else {
                                    C09DR c09dr6 = c1683080tn516.b;
                                    if (c09dr6 == null) {
                                        return;
                                    }
                                    c09dr6.resume();
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    lValueOf = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("video_plugin seek position is invalid ");
                sb3.append(lValueOf);
                sb3.append('.');
                ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb3));
            }
        }
    }

    public final void LJ(String str, JSONObject jSONObject) {
        try {
            InterfaceC1683130tnA interfaceC1683130tnA = this.LIZ;
            if (interfaceC1683130tnA != null) {
                interfaceC1683130tnA.LIZ(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.lot3.mix27.vid203", "weinv1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("MixRenderVideoPlugin", "video_plugin webInvoke fail.", e);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0tn7, java.lang.Object] */
    public C1683090tn6(InterfaceC1683130tnA interfaceC1683130tnA, JSONObject properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        this.LIZ = interfaceC1683130tnA;
        ?? r3 = new InterfaceC1683110tn8() { // from class: X.0tn7
            @Override // X.InterfaceC1683110tn8
            public final void LIZ() {
                this.LIZ.LJ("onBindError", new JSONObject());
            }

            @Override // X.InterfaceC1683110tn8
            public final void LIZIZ() {
                this.LIZ.LJ("onBindEnded", new JSONObject());
            }

            @Override // X.InterfaceC1683110tn8
            public final void onLoading() {
                this.LIZ.LJ("onBindLoading", new JSONObject());
            }

            @Override // X.InterfaceC1683110tn8
            public final void onPause() {
                this.LIZ.LJ("onBindPause", new JSONObject());
            }

            @Override // X.InterfaceC1683110tn8
            public final void onPlay() {
                this.LIZ.LJ("onBindPlay", new JSONObject());
            }

            @Override // X.InterfaceC1683110tn8
            public final void onRenderFirstFrame() {
                this.LIZ.LJ("onBindRenderFirstFrame", new JSONObject());
            }

            @Override // X.InterfaceC1683110tn8
            public final void LIZJ(long j, long j2) throws JSONException {
                C1683090tn6 c1683090tn6 = this.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("current", j);
                jSONObject.put("total", j2);
                c1683090tn6.LJ("onBindProgress", jSONObject);
            }
        };
        this.LIZLLL = r3;
        if (interfaceC1683130tnA != null) {
            this.LIZIZ = new FrameLayout(interfaceC1683130tnA.getContext());
            Context context = interfaceC1683130tnA.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1683080tn5 c1683080tn5 = new C1683080tn5(context);
            this.LIZJ = c1683080tn5;
            ((ArrayList) c1683080tn5.r).add(r3);
            FrameLayout frameLayout = this.LIZIZ;
            C1683080tn5 c1683080tn52 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerView");
                frameLayout = null;
            }
            C1683080tn5 c1683080tn53 = this.LIZJ;
            if (c1683080tn53 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mixRenderPlayerView");
            } else {
                c1683080tn52 = c1683080tn53;
            }
            frameLayout.addView(c1683080tn52, -1, -1);
        }
        LIZLLL(properties);
    }

    @Override // X.InterfaceC2339011GaO
    public final void LIZIZ(String func, JSONObject jSONObject, InterfaceC1683140tnB interfaceC1683140tnB) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(func, "func");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_plugin invoke func=");
        sb.append(func);
        sb.append(" params=");
        sb.append(jSONObject);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual("update", func)) {
            if (jSONObject != null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("properties");
            } else {
                jSONObjectOptJSONObject = null;
            }
            LIZLLL(jSONObjectOptJSONObject);
            if (interfaceC1683140tnB != null) {
                interfaceC1683140tnB.LIZ(C1810810x76.LIZJ);
                return;
            }
            return;
        }
        if (interfaceC1683140tnB == null) {
            return;
        }
        interfaceC1683140tnB.LIZ(C1810810x76.LIZLLL);
    }
}
