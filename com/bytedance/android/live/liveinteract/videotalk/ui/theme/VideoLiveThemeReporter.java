package com.bytedance.android.live.liveinteract.videotalk.ui.theme;

import X.C274780Aj3;
import X.C309360Bxj;
import X.C310460BzV;
import X.InterfaceC1162204Zt;
import android.os.SystemClock;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.ui.LiveThemeCallback;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoLiveThemeReporter implements LiveThemeCallback {
    public static final Lazy<VideoLiveThemeReporter> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(153));
    public long LIZJ;
    public IVoiceLiveTheme LIZLLL;
    public boolean LIZ = false;
    public final int LIZIZ = 3;
    public final Map<String, String> LJ = new LinkedHashMap();

    @Override // com.bytedance.android.live.ui.LiveThemeCallback
    public final void onThemeEnd(IVoiceLiveTheme iVoiceLiveTheme) {
        long jElapsedRealtime;
        if (Intrinsics.areEqual(this.LIZLLL, iVoiceLiveTheme)) {
            return;
        }
        if (this.LIZJ > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZJ;
        } else {
            jElapsedRealtime = 0;
        }
        LIZJ(jElapsedRealtime, iVoiceLiveTheme, false);
        this.LIZLLL = null;
        this.LIZJ = 0L;
        ((LinkedHashMap) this.LJ).clear();
    }

    @Override // com.bytedance.android.live.ui.LiveThemeCallback
    public final void onThemeStart(IVoiceLiveTheme iVoiceLiveTheme) {
        boolean z;
        if (iVoiceLiveTheme == null || Intrinsics.areEqual(this.LIZLLL, iVoiceLiveTheme) || iVoiceLiveTheme.getBgType() != 3) {
            return;
        }
        if (!this.LIZ) {
            TalkRoomLogUtils.LJJLIIIJILLIZJL(iVoiceLiveTheme, this.LIZIZ);
        } else {
            if (this.LIZLLL != null) {
                z = true;
            } else {
                z = false;
            }
            C310460BzV.LIZ(iVoiceLiveTheme, z, iVoiceLiveTheme.getBgType());
        }
        this.LIZJ = SystemClock.elapsedRealtime();
        this.LIZLLL = iVoiceLiveTheme;
        LIZ(iVoiceLiveTheme);
    }

    @Override // com.bytedance.android.live.ui.LiveThemeCallback
    public final void onThemeChanged(IVoiceLiveTheme iVoiceLiveTheme) {
        boolean z = false;
        if (iVoiceLiveTheme != null) {
            if (iVoiceLiveTheme.getChoosing()) {
                iVoiceLiveTheme.setChoosing(false);
                return;
            }
            if (iVoiceLiveTheme.getBgType() != 3 || Intrinsics.areEqual(this.LIZLLL, iVoiceLiveTheme)) {
                return;
            }
            if (!this.LIZ) {
                TalkRoomLogUtils.LJJLIIIJILLIZJL(iVoiceLiveTheme, this.LIZIZ);
            } else {
                if (this.LIZLLL != null) {
                    z = true;
                }
                C310460BzV.LIZ(iVoiceLiveTheme, z, iVoiceLiveTheme.getBgType());
            }
            long jElapsedRealtime = 0;
            if (this.LIZJ > 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZJ;
            }
            LIZJ(jElapsedRealtime, iVoiceLiveTheme, true);
            this.LIZJ = SystemClock.elapsedRealtime();
            this.LIZLLL = iVoiceLiveTheme;
            LIZ(iVoiceLiveTheme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r14) {
        /*
            r13 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r13.LJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.util.Map<java.lang.String, java.lang.String> r6 = r13.LJ
            boolean r0 = r13.LIZ
            java.lang.String r8 = "dynamic"
            java.lang.String r7 = "pic_type"
            r5 = 2
            java.lang.String r12 = "static"
            r4 = 1
            java.lang.String r3 = "play_mode"
            java.lang.String r9 = "template_id"
            r11 = 0
            java.lang.String r1 = "pic_uri"
            java.lang.String r10 = ""
            if (r0 == 0) goto L60
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r14 == 0) goto L2b
            java.lang.String r0 = r14.getImageUri()
            if (r0 != 0) goto L2c
        L2b:
            r0 = r10
        L2c:
            r2.put(r1, r0)
            if (r14 == 0) goto L39
            long r0 = r14.getId()
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
        L39:
            java.lang.String r0 = java.lang.String.valueOf(r11)
            r2.put(r9, r0)
            int r0 = r13.LIZIZ
            r13.LIZIZ(r0, r2)
            if (r14 == 0) goto L4f
            int r0 = r14.getFormatType()
            if (r0 == r4) goto L5e
            if (r0 == r5) goto L50
        L4f:
            r8 = r10
        L50:
            r2.put(r7, r8)
            java.lang.String r0 = X.C297540Bef.LIZIZ()
            r2.put(r3, r0)
        L5a:
            r6.putAll(r2)
            return
        L5e:
            r8 = r12
            goto L50
        L60:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            if (r14 == 0) goto L6d
            java.lang.String r0 = r14.getImageUri()
            if (r0 != 0) goto L6e
        L6d:
            r0 = r10
        L6e:
            r2.put(r1, r0)
            if (r14 == 0) goto L7b
            long r0 = r14.getId()
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
        L7b:
            java.lang.String r0 = java.lang.String.valueOf(r11)
            r2.put(r9, r0)
            int r0 = r13.LIZIZ
            r13.LIZIZ(r0, r2)
            if (r14 == 0) goto L91
            int r0 = r14.getFormatType()
            if (r0 == r4) goto L9d
            if (r0 == r5) goto L92
        L91:
            r8 = r10
        L92:
            r2.put(r7, r8)
            java.lang.String r0 = X.C297540Bef.LIZIZ()
            r2.put(r3, r0)
            goto L5a
        L9d:
            r8 = r12
            goto L92
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.ui.theme.VideoLiveThemeReporter.LIZ(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme):void");
    }

    public final void LIZIZ(int i, Map map) {
        if (i != 1) {
            IRoom value = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 100) {
                                map.put("live_type", "voice_live");
                                map.put("function_type", "chorus");
                            }
                        } else {
                            map.put("live_type", "voice_live");
                            map.put("function_type", "live");
                        }
                    } else {
                        map.put("live_type", "video_live");
                        map.put("function_type", "ktv");
                    }
                } else {
                    map.put("live_type", "video_live");
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
                }
            } else {
                map.put("live_type", "voice_live");
                map.put("function_type", "radio");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                }
                if (LinkMicPlayMode.isEqualOnVoice(value)) {
                    map.put("function_type", "party");
                }
            }
        } else {
            map.put("live_type", "voice_live");
            map.put("function_type", "ktv");
        }
        map.put("function_type2", TalkRoomLogUtils.LJIIIIZZ);
    }

    public final void LIZJ(long j, IVoiceLiveTheme iVoiceLiveTheme, boolean z) {
        String str;
        Long lValueOf;
        if (this.LIZ) {
            if (j != 0) {
                Map<String, String> map = this.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(j);
                map.put("duration", StringBuilderCache.release(sb));
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_theme_select_duration", MapsKt__MapsKt.toMap(this.LJ), IRoom.class, C274780Aj3.class);
                return;
            }
            return;
        }
        if (j == 0) {
            return;
        }
        Map<String, String> map2 = this.LJ;
        if (!z) {
            if (iVoiceLiveTheme != null && iVoiceLiveTheme.getChangeByAnchor()) {
                iVoiceLiveTheme.setChangeByAnchor(false);
                str = "anchor";
            } else {
                str = "leave";
            }
        } else {
            str = "anchor";
        }
        map2.put("end_type", str);
        Map<String, String> map3 = this.LJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(j);
        map3.put("duration", StringBuilderCache.release(sb2));
        Map<String, String> map4 = this.LJ;
        if (iVoiceLiveTheme != null) {
            lValueOf = Long.valueOf(iVoiceLiveTheme.getId());
        } else {
            lValueOf = null;
        }
        map4.put("template_id", String.valueOf(lValueOf));
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_theme_duration", MapsKt__MapsKt.toMap(this.LJ), IRoom.class, C274780Aj3.class);
    }
}
