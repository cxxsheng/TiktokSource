package X;

import com.bytedance.android.gamecp.common.model.GameBizType;

/* renamed from: X.120E, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C120E {
    public static GameBizType LIZ(Integer num) {
        GameBizType gameBizType;
        GameBizType[] gameBizTypeArrValues = GameBizType.values();
        int length = gameBizTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                gameBizType = gameBizTypeArrValues[i];
                int type = gameBizType.getType();
                if (num != null && type == num.intValue()) {
                    break;
                }
                i++;
            } else {
                gameBizType = GameBizType.None;
                break;
            }
        }
        gameBizType.setValue(num);
        return gameBizType;
    }
}
