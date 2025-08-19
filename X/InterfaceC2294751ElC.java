package X;

import com.bytedance.map.api.animation.AnimationStyle;
import com.bytedance.map.api.model.BDMarkerOptions;
import com.bytedance.map.api.model.IMarker;
import com.lynx.react.bridge.ReadableMap;
import java.util.List;

/* renamed from: X.1ElC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2294751ElC {
    IMarker addMarker(BDMarkerOptions bDMarkerOptions, boolean z);

    BDMarkerOptions genMarkerOptions(ReadableMap readableMap, float f, float f2, boolean z);

    List<AnimationStyle> parseAnimationStyle(ReadableMap readableMap);

    void removeMarker(IMarker iMarker, boolean z);

    void startMarkerAnimation(IMarker iMarker, List<AnimationStyle> list);
}
