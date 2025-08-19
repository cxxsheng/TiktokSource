package X;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.view.SurfaceView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.063l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15878063l {
    public static final HashMap<Long, ArrayList<HashMap<String, String>>> LIZ = new HashMap<>();
    public static final HashMap<Long, Integer> LIZIZ = new HashMap<>();

    public static void LIZIZ(SurfaceView surfaceView, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC15880063n pixelCopyOnPixelCopyFinishedListenerC15880063n, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC15880063n, transmitHandler);
            return;
        }
        Object[] objArr = {surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC15880063n, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC15880063n, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(1527633177);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC15880063n, transmitHandler);
    }

    public static void LIZ(Room room, int i, HashMap map) {
        HashMap<Long, ArrayList<HashMap<String, String>>> map2 = LIZ;
        if (map2.get(Long.valueOf(room.getId())) == null) {
            map2.put(Long.valueOf(room.getId()), new ArrayList<>());
        }
        if (i < C1571005yj.LIZ.getValue().LJ()) {
            ArrayList<HashMap<String, String>> arrayList = map2.get(Long.valueOf(room.getId()));
            if (arrayList != null) {
                arrayList.add(map);
                return;
            }
            return;
        }
        ArrayList<HashMap<String, String>> arrayList2 = map2.get(Long.valueOf(room.getRoomId()));
        if (arrayList2 == null) {
            return;
        }
        arrayList2.clear();
    }
}
