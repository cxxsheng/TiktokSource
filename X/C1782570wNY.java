package X;

import com.minigame.merge.miniapp.component.nativeview.camera.Camera;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* renamed from: X.0wNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1782570wNY {
    public String LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public boolean LJFF;
    public double LJI;
    public boolean LJII;
    public double LJIIIIZZ;
    public boolean LJIIIZ;
    public Camera.ResolutionLevel LJIIJ;
    public boolean LJIIJJI;
    public Camera.DevicePosition LJIIL;
    public boolean LJIILIIL;
    public Camera.FlashMode LJIILJJIL;
    public boolean LJIILL;
    public Camera.FrameSizeLevel LJIILLIIL;
    public boolean LJIIZILJ;

    public static C1782570wNY LIZ(ParamsProvider paramsProvider) {
        C1782570wNY c1782570wNY = new C1782570wNY();
        JSONObject jSONObjectAsJsonObj = paramsProvider.asJsonObj();
        c1782570wNY.LIZ = jSONObjectAsJsonObj.optString("data", "");
        c1782570wNY.LIZIZ = jSONObjectAsJsonObj.has("data");
        c1782570wNY.LIZJ = jSONObjectAsJsonObj.optInt("top", 0);
        c1782570wNY.LIZLLL = jSONObjectAsJsonObj.has("top");
        c1782570wNY.LJ = jSONObjectAsJsonObj.optInt("left", 0);
        c1782570wNY.LJFF = jSONObjectAsJsonObj.has("left");
        c1782570wNY.LJI = jSONObjectAsJsonObj.optDouble("width", 0.0d);
        c1782570wNY.LJII = jSONObjectAsJsonObj.has("width");
        c1782570wNY.LJIIIIZZ = jSONObjectAsJsonObj.optDouble("height", 0.0d);
        c1782570wNY.LJIIIZ = jSONObjectAsJsonObj.has("height");
        c1782570wNY.LJIIJ = Camera.ResolutionLevel.getResolutionLevelByName(jSONObjectAsJsonObj.optString("resolution"), Camera.ResolutionLevel.MEDIUM);
        c1782570wNY.LJIIJJI = jSONObjectAsJsonObj.has("resolution");
        c1782570wNY.LJIIL = Camera.DevicePosition.getDevicePositionByName(jSONObjectAsJsonObj.optString("devicePosition"), Camera.DevicePosition.BACK);
        c1782570wNY.LJIILIIL = jSONObjectAsJsonObj.has("devicePosition");
        c1782570wNY.LJIILJJIL = Camera.FlashMode.getFlashByName(jSONObjectAsJsonObj.optString("flash"), Camera.FlashMode.AUTO);
        c1782570wNY.LJIILL = jSONObjectAsJsonObj.has("flash");
        c1782570wNY.LJIILLIIL = Camera.FrameSizeLevel.getFrameSizeLevelByName(jSONObjectAsJsonObj.optString("frameSize"), Camera.FrameSizeLevel.MEDIUM);
        c1782570wNY.LJIIZILJ = jSONObjectAsJsonObj.has("frameSize");
        return c1782570wNY;
    }
}
