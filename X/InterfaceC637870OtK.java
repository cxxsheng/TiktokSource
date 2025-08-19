package X;

import com.ss.avframework.livestreamv2.filter.IFilterManager;
import kotlin.Pair;

/* renamed from: X.0OtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC637870OtK {
    void LIZLLL(IFilterManager.FaceDetectListener faceDetectListener, IFilterManager.ExpressionDetectListener expressionDetectListener, IFilterManager.EffectMsgListener effectMsgListener);

    void LJ();

    int LJI(boolean z);

    void LJIIIZ();

    void LJIIJ(boolean z, Pair<Integer, Integer> pair, Boolean bool);

    void LJIIJJI(C1599420rc9 c1599420rc9);

    void enableEffect(boolean z);

    int sendEffectMsg(int i, int i2, int i3, String str);

    void setRenderCacheString(String str, String str2);
}
