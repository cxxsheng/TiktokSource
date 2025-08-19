package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289510jYI {
    public static final HashMap<String, C1289540jYL> LIZ = new HashMap<>();
    public static final int LIZIZ = -1;

    public static int LIZIZ(Aweme aweme) {
        AnchorInfo anchorInfo;
        Integer type;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
            return type.intValue();
        }
        return -1;
    }

    public static long LIZJ(Aweme aweme) {
        DanmakuControlStruct danmakuControlStruct;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
            if (danmakuControlStruct2 != null) {
                return danmakuControlStruct2.danmakuCnt;
            }
            return 0L;
        }
        return -1L;
    }

    @JvmStatic
    public static final C1289540jYL LIZ(String str) {
        HashMap<String, C1289540jYL> map = LIZ;
        C1289540jYL c1289540jYL = map.get(str);
        if (c1289540jYL != null) {
            return c1289540jYL;
        }
        C1289540jYL c1289540jYLAcquire = C1289540jYL.LIZJ.acquire();
        if (c1289540jYLAcquire == null) {
            c1289540jYLAcquire = new C1289540jYL();
        }
        map.put(str, c1289540jYLAcquire);
        Intrinsics.checkNotNull(c1289540jYLAcquire);
        return c1289540jYLAcquire;
    }

    @JvmStatic
    public static final void LIZLLL(Aweme aweme, String type) {
        String str;
        boolean zIsHorizontal;
        String str2;
        FeedEventCardInfo feedEventCardInfo;
        String str3;
        Intrinsics.checkNotNullParameter(type, "type");
        C1289540jYL c1289540jYLLIZ = LIZ(type);
        String str4 = null;
        if (aweme != null) {
            str = aweme.configType;
        } else {
            str = null;
        }
        Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
        c1289540jYLLIZ.LIZIZ("cur_config_type", str);
        if (aweme != null) {
            zIsHorizontal = aweme.isHorizontal();
        } else {
            zIsHorizontal = false;
        }
        c1289540jYLLIZ.LIZ(Boolean.valueOf(zIsHorizontal), "cur_horizontal_type");
        c1289540jYLLIZ.LIZ(Integer.valueOf(LIZIZ(aweme)), "cur_anchor_type");
        c1289540jYLLIZ.LIZ(Long.valueOf(LIZJ(aweme)), "cur_danmaku_cnt");
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (str3 = feedEventCardInfo.schema) != null) {
            c1289540jYLLIZ.LIZIZ("cur_bullet_schema", str3);
        }
        StringBuilder sb = StringBuilderCache.get();
        if (aweme != null) {
            str2 = aweme.configType;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append('_');
        if (aweme != null) {
            str4 = aweme.holderType;
        }
        sb.append(str4);
        c1289540jYLLIZ.LIZIZ("cur_config_holder", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(FpsMonitor monitor, String type, Aweme aweme) {
        String str;
        String str2;
        boolean zIsHorizontal;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(type, "type");
        C1289540jYL c1289540jYLLIZ = LIZ(type);
        if (aweme != null) {
            str = aweme.configType;
        } else {
            str = null;
        }
        if (str == null) {
            if (c1289540jYLLIZ.LIZIZ == null) {
                c1289540jYLLIZ.LIZIZ = new HashMap();
            }
            ((HashMap) c1289540jYLLIZ.LIZIZ).put("flag_next_aweme", aweme);
            monitor.LIZLLL();
            if (aweme != null) {
                zIsHorizontal = aweme.isHorizontal();
            } else {
                zIsHorizontal = false;
            }
        } else {
            Intrinsics.checkNotNullParameter(c1289540jYLLIZ, "<this>");
            c1289540jYLLIZ.LIZIZ("next_config_type", str);
            if (aweme != null) {
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null && (str2 = feedEventCardInfo.schema) != null) {
                    c1289540jYLLIZ.LIZIZ("next_bullet_schema", str2);
                }
                zIsHorizontal = aweme.isHorizontal();
            }
            zIsHorizontal = false;
        }
        c1289540jYLLIZ.LIZ(Boolean.valueOf(zIsHorizontal), "next_horizontal_type");
        c1289540jYLLIZ.LIZ(Integer.valueOf(LIZIZ(aweme)), "next_anchor_type");
        c1289540jYLLIZ.LIZ(Long.valueOf(LIZJ(aweme)), "next_danmaku_cnt");
    }
}
