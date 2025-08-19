package X;

import O.O;
import android.text.SpannableString;
import com.GlobalProxyLancet;
import com.bytedance.android.digitalman.api.depend.SEIFromType;
import com.bytedance.android.format.live.message.LiveVideoSEIMsgLiveContent;
import com.bytedance.android.format.live.message.LiveVideoSEIMsgType;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainEvent;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Dzk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278291Dzk {
    public static final /* synthetic */ int LJIIJ = 0;
    public FormatLiveRoom.RtcInfo LIZ;
    public long LIZIZ;
    public C1E0D LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final HashSet<String> LJI = new HashSet<>();
    public final HashSet<String> LJII = new HashSet<>();
    public String LJIIIIZZ = "";
    public final String LJIIIZ;

    public C2278291Dzk() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJIIIZ = string;
    }

    public final void LIZ(FormatLiveExplainEvent formatLiveExplainEvent) {
        FormatLiveExplainEvent.EventType eventType;
        if (!formatLiveExplainEvent.LIZJ && (eventType = formatLiveExplainEvent.LIZ) != FormatLiveExplainEvent.EventType.UNKNOWN) {
            FormatLiveExplainEvent.EventType eventType2 = FormatLiveExplainEvent.EventType.END;
            boolean z = true;
            if (eventType != eventType2 && formatLiveExplainEvent.LIZIZ.length() == 0) {
                return;
            }
            if (formatLiveExplainEvent.LIZ == FormatLiveExplainEvent.EventType.START) {
                this.LJIIIIZZ = formatLiveExplainEvent.LJ;
                C1E0D c1e0d = this.LIZJ;
                if (c1e0d != null) {
                    c1e0d.onStartExplainEvent(formatLiveExplainEvent);
                }
            }
            if (this.LJIIIIZZ.length() > 0 && formatLiveExplainEvent.LIZ == eventType2) {
                formatLiveExplainEvent.LIZ(this.LJIIIIZZ);
                this.LJIIIIZZ = "";
            }
            String str = formatLiveExplainEvent.LJ;
            if (str != null && str.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showMessage ");
                sb.append(formatLiveExplainEvent.LIZIZ);
                ALogger.i("FormatLiveRtcSeiHandler", StringBuilderCache.release(sb));
                C1E0D c1e0d2 = this.LIZJ;
                if (c1e0d2 != null) {
                    C1E1A c1e1a = new C1E1A();
                    c1e1a.LIZ = new SpannableString(formatLiveExplainEvent.LIZIZ);
                    String str2 = formatLiveExplainEvent.LJ;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    c1e1a.LIZIZ = str2;
                    c1e1a.LJ = false;
                    c1e1a.LJI = false;
                    c1e1a.LJIIJ = FormatLiveBaseMessage.MessageType.CHAT.getType();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LJIIIZ);
                    sb2.append(formatLiveExplainEvent.LJ);
                    String strRelease = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                    c1e1a.LJIIL = strRelease;
                    c1e1a.LJIILIIL = true;
                    c1e1a.LJIJI = formatLiveExplainEvent.LIZLLL;
                    if (formatLiveExplainEvent.LIZ != eventType2) {
                        z = false;
                    }
                    c1e1a.LJIILJJIL = z;
                    c1e0d2.LIZLLL(c1e1a);
                }
            }
        }
    }

    public final void LIZIZ(C1881010ywK event) {
        String videoUid;
        C1E0D c1e0d;
        String strLIZ;
        C1E0D c1e0d2;
        Object objFromJson;
        LiveVideoSEIMsgLiveContent liveVideoSEIMsgLiveContent;
        boolean z;
        C1E0D c1e0d3;
        String serverUid;
        Intrinsics.checkNotNullParameter(event, "event");
        SEIFromType sEIFromType = event.LIZ.LIZ;
        int[] iArr = C1881030ywM.LIZ;
        int i = iArr[sEIFromType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                String str = event.LIZ.LIZJ;
                FormatLiveRoom.RtcInfo rtcInfo = this.LIZ;
                if (rtcInfo != null) {
                    serverUid = rtcInfo.getServerUid();
                } else {
                    serverUid = null;
                }
                if (!Intrinsics.areEqual(str, serverUid)) {
                    ALogger.i("FormatLiveRtcSeiHandler", "receive other room Server SEI, return");
                    return;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            String str2 = event.LIZ.LIZJ;
            FormatLiveRoom.RtcInfo rtcInfo2 = this.LIZ;
            if (rtcInfo2 != null) {
                videoUid = rtcInfo2.getVideoUid();
            } else {
                videoUid = null;
            }
            if (!Intrinsics.areEqual(str2, videoUid)) {
                ALogger.i("FormatLiveRtcSeiHandler", "receive other room DHMan SEI, return");
                return;
            }
        }
        ByteBuffer byteBuffer = event.LIZ.LIZIZ;
        if (byteBuffer == null) {
            return;
        }
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.position(0);
        byteBuffer.limit(byteBuffer.capacity());
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
        JSONArray jSONArrayOptJSONArray = new JSONObject(new String(bArr, Charsets.UTF_8)).optJSONArray("msgs");
        if (jSONArrayOptJSONArray != null) {
            int i2 = iArr[event.LIZ.LIZ.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (!this.LJ) {
                        FormatUtil.LJIIZILJ("收到第一波SEI数据: ServerUid");
                        this.LJ = true;
                    }
                    int length = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i3);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                        C549301yK c549301yK = (C549301yK) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C549301yK.class);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parseServerSEI: ");
                        sb.append(c549301yK);
                        ALogger.d("FormatLiveRtcSeiHandler", StringBuilderCache.release(sb));
                        int iLIZIZ = c549301yK.LIZIZ();
                        if (iLIZIZ == LiveVideoSEIMsgType.LiveVideoSEIMsgType_LiveContent.getType()) {
                            Intrinsics.checkNotNull(c549301yK);
                            try {
                                objFromJson = new Gson().fromJson(c549301yK.LIZ(), LiveVideoSEIMsgLiveContent.class);
                                try {
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    th = th;
                                    CatcherTrace.reportThrowable(th, "c.b.a.for.rt.FormatLiveRtcSeiHandler", "handleContentSei", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    liveVideoSEIMsgLiveContent = (LiveVideoSEIMsgLiveContent) objFromJson;
                                    if (liveVideoSEIMsgLiveContent == null) {
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                objFromJson = null;
                            }
                            liveVideoSEIMsgLiveContent = (LiveVideoSEIMsgLiveContent) objFromJson;
                            if (liveVideoSEIMsgLiveContent == null && liveVideoSEIMsgLiveContent.LIZJ() == LiveVideoSEIMsgLiveContent.LiveContentPresentMode.LiveContentPresentMode_SelfTalk.getMode()) {
                                if (!this.LJFF && !liveVideoSEIMsgLiveContent.LIZIZ() && (c1e0d3 = this.LIZJ) != null && c1e0d3.LIZ()) {
                                    this.LJFF = true;
                                    EventBusWrapper.post(new C959380axp(true));
                                    EventBusWrapper.post(new C0USQ(false));
                                    FormatUtil.LJIJ("讲解中...");
                                    ALogger.i("FormatLiveRtcSeiHandler", "dispatch FormatLiveExplainSEIEvent start");
                                }
                                String strLIZ2 = liveVideoSEIMsgLiveContent.LIZ();
                                if (strLIZ2 != null) {
                                    if (liveVideoSEIMsgLiveContent.LIZIZ() && !this.LJII.contains(strLIZ2)) {
                                        this.LJII.add(strLIZ2);
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!liveVideoSEIMsgLiveContent.LIZIZ() && !this.LJI.contains(strLIZ2)) {
                                        this.LJI.add(strLIZ2);
                                    } else if (z) {
                                    }
                                    ALogger.i("FormatLiveRtcSeiHandler", O.C("dispatch explain: ", strLIZ2, " isLoading = ", Boolean.valueOf(liveVideoSEIMsgLiveContent.LIZIZ()), " text = ", liveVideoSEIMsgLiveContent.LJFF()));
                                    FormatLiveExplainEvent formatLiveExplainEvent = new FormatLiveExplainEvent();
                                    formatLiveExplainEvent.LIZIZ(FormatLiveExplainEvent.EventType.START);
                                    String strLJFF = liveVideoSEIMsgLiveContent.LJFF();
                                    String str3 = "";
                                    if (strLJFF == null) {
                                        strLJFF = "";
                                    }
                                    formatLiveExplainEvent.LIZIZ = strLJFF;
                                    formatLiveExplainEvent.LIZJ = liveVideoSEIMsgLiveContent.LIZIZ();
                                    formatLiveExplainEvent.LIZLLL = liveVideoSEIMsgLiveContent.LJII();
                                    String strLIZLLL = liveVideoSEIMsgLiveContent.LIZLLL();
                                    if (strLIZLLL == null) {
                                        strLIZLLL = "";
                                    }
                                    formatLiveExplainEvent.LJ = strLIZLLL;
                                    String strLJ = liveVideoSEIMsgLiveContent.LJ();
                                    if (strLJ != null) {
                                        str3 = strLJ;
                                    }
                                    formatLiveExplainEvent.LJFF = str3;
                                    formatLiveExplainEvent.LJI = liveVideoSEIMsgLiveContent.LJI();
                                    LIZ(formatLiveExplainEvent);
                                }
                            }
                        } else if (iLIZIZ == LiveVideoSEIMsgType.LiveVideoSEIMsgType_LiveContentEnd.getType()) {
                            Intrinsics.checkNotNull(c549301yK);
                            LIZJ("normal end", false);
                        }
                    }
                    return;
                }
                return;
            }
            if (!this.LIZLLL) {
                FormatUtil.LJIIZILJ("收到第一波SEI数据: VideoUid");
                this.LIZLLL = true;
            }
            int length2 = jSONArrayOptJSONArray.length();
            for (int i4 = 0; i4 < length2; i4++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i4);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "this.getJSONObject(i)");
                C549301yK c549301yK2 = (C549301yK) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), C549301yK.class);
                int iLIZIZ2 = c549301yK2.LIZIZ();
                if (iLIZIZ2 == LiveVideoSEIMsgType.LiveVideoSEIMsgType_Subtitle.getType()) {
                    C01MX c01mx = (C01MX) GsonProtectorUtils.fromJson(new Gson(), c549301yK2.LIZ(), C01MX.class);
                    if (c01mx != null && (strLIZ = c01mx.LIZ()) != null && (c1e0d2 = this.LIZJ) != null) {
                        c1e0d2.updateSubtitle(strLIZ);
                    }
                } else if (iLIZIZ2 == LiveVideoSEIMsgType.LiveVideoSEIMsgType_Product.getType()) {
                    C2277461DyP c2277461DyP = (C2277461DyP) GsonProtectorUtils.fromJson(new Gson(), c549301yK2.LIZ(), C2277461DyP.class);
                    c2277461DyP.LIZLLL = true;
                    c2277461DyP.LJ = "sei_msg";
                    if (c2277461DyP.LIZ() != this.LIZIZ) {
                        ALogger.i("FormatLiveRtcSeiHandler", "the product is not belong to the room, return");
                        return;
                    }
                    C1E0D c1e0d4 = this.LIZJ;
                    if (c1e0d4 != null) {
                        Intrinsics.checkNotNull(c2277461DyP);
                        c1e0d4.LIZJ(c2277461DyP);
                    }
                } else if (iLIZIZ2 == LiveVideoSEIMsgType.LiveVideoSEIMsgType_ProductFlush.getType() && (c1e0d = this.LIZJ) != null) {
                    C2277461DyP c2277461DyP2 = new C2277461DyP();
                    c2277461DyP2.LIZLLL = false;
                    c2277461DyP2.LJ = "sei_msg";
                    c1e0d.LIZJ(c2277461DyP2);
                }
            }
        }
    }

    public final void LIZJ(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LJFF) {
            this.LJFF = false;
            EventBusWrapper.post(new C959380axp(false));
        }
        FormatLiveExplainEvent formatLiveExplainEvent = new FormatLiveExplainEvent();
        formatLiveExplainEvent.LIZIZ(FormatLiveExplainEvent.EventType.END);
        LIZ(formatLiveExplainEvent);
        FormatUtil.LJIJ("讲解结束！");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch FormatLiveExplainSEIEvent end: ");
        sb.append(reason);
        ALogger.i("FormatLiveRtcSeiHandler", StringBuilderCache.release(sb));
        if (z) {
            ALogger.i("FormatLiveRtcSeiHandler", "clear explain set");
            this.LJI.clear();
            this.LJII.clear();
            C1E0D c1e0d = this.LIZJ;
            if (c1e0d != null) {
                c1e0d.LIZIZ();
            }
        }
    }
}
