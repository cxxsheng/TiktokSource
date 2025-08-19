package com.bytedance.android.livehostapi.business.depend.xplay;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class XplayStartParams {
    public int LIZJ;
    public int LIZLLL;
    public int LJFF;
    public int LJI;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public Object LJIIZILJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIL;
    public boolean LJJ;
    public Context LJJI;
    public JSONArray LJJIFFI;
    public int LJJII;
    public String LIZ = "";
    public String LIZIZ = "";
    public final String LJ = "";
    public Map<String, ? extends Object> LJII = new LinkedHashMap();
    public Map<String, ? extends Object> LJIIIIZZ = new LinkedHashMap();
    public Map<String, ? extends Object> LJIIIZ = new LinkedHashMap();
    public final Map<String, ? extends Object> LJIIJ = new LinkedHashMap();
    public int LJIJ = 1;
    public List<String> LJIJJLI = new ArrayList();

    public final void setDisplayHeight(int i) {
        this.LIZLLL = i;
    }

    public final void setDisplayWidth(int i) {
        this.LIZJ = i;
    }

    public final void setEglContext(Object obj) {
        this.LJIIZILJ = obj;
    }

    public final void setEnableAudioFrame(boolean z) {
        this.LJIILJJIL = z;
    }

    public final void setEnableRTCMulti(boolean z) {
        this.LJIIJJI = z;
    }

    public final void setEnableVideoFrame(boolean z) {
        this.LJIILIIL = z;
    }

    public final void setHeightRatio(int i) {
        this.LJI = i;
    }

    public final void setMuteAudioPlayback(boolean z) {
        this.LJIIL = z;
    }

    public final void setUseTextureView(boolean z) {
        this.LJIILLIIL = z;
    }

    public final void setVideoFrameFormat(int i) {
        this.LJIJ = i;
    }

    public final void setVideoSimulcast(JSONArray jSONArray) {
        this.LJJIFFI = jSONArray;
    }

    public final void setWidthRatio(int i) {
        this.LJFF = i;
    }

    public final void setChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void setExtraToGame(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJII = map;
    }

    public final void setExtraToServer(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJIIIIZZ = map;
    }

    public final void setGameId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void setMonitorCommonParams(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJIIIZ = map;
    }
}
