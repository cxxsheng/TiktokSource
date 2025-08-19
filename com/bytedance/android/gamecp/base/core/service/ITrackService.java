package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;
import X.C1759480vmJ;
import X.C19697811vJ;
import X.C19718911yi;
import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes35.dex */
public interface ITrackService extends C0PEI {

    public static final class DefaultImpls {
    }

    void LJIIL(View view, String str, Map<String, String> map);

    void LJIJJLI(Map<String, String> map);

    @Deprecated(message = "使用monitorAppear方法代替")
    C19697811vJ LJJI(long j, float f, boolean z, boolean z2);

    @Deprecated(message = "")
    Map<String, String> LJJIIZI();

    void LJJIJIL(C19718911yi c19718911yi, float f, boolean z, boolean z2, Rect rect, C1759480vmJ c1759480vmJ);

    void LJJIZ(View view, HashMap<String, Object> map, Map<String, ? extends Object> map2, boolean z);

    void LJJJ(View view, Map<String, ? extends Object> map);

    void LJJJJIZL(View view, String str, int i, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, boolean z);

    void LJJJJL(View view, Map map);

    void LJJJJLI(View view, HashMap<String, Object> map);

    Map<String, String> LJJJJZI(View view, String str);

    boolean LJJJZ(C19718911yi c19718911yi);

    String LJJLIIIJILLIZJL(int i, View view, boolean z);

    void LJJLIIIJL(Object obj);

    void LJJLL(View view, Map map);

    void LJLLI(View view);

    void LJLLLLLL(View view, int i, boolean z, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, float f);

    void LLFF(Object obj);

    void LLI(View view, Map<String, ? extends Map<String, String>> map);

    void LLIIJI(Object obj, View view, String str, Map map, Map map2, boolean z, String str2);

    Map<String, Object> getViewTrackData(View view);

    void sendLog(String str, Map<String, String> map);
}
