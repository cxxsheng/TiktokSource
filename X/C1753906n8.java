package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06n8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1753906n8 implements InterfaceC1758906nw, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1758906nw
    public final List<Resolution> LIZ(String str) {
        VideoModel videoModelLJ;
        if (str == null || (videoModelLJ = AnonymousClass0732.LJ(str)) == null) {
            return null;
        }
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZIZ;
        if (C907870Zck.LIZJ(pluginProperty.LIZ().getKey())) {
            C289910BHu.LJ(pluginProperty, AnonymousClass0731.LIZ.LIZ());
        }
        VideoResolutionItem videoResolutionItemLIZ = pluginProperty.LIZ();
        PluginProperty<VideoResolutionItem> pluginProperty2 = AnonymousClass0731.LIZ;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, videoResolutionItemLIZ);
        Resolution[] supportResolutions = videoModelLJ.getSupportResolutions();
        Intrinsics.checkNotNull(supportResolutions);
        return ArraysKt___ArraysKt.toList(supportResolutions);
    }

    @Override // X.InterfaceC1758906nw
    public final Resolution LIZIZ(String str) {
        VideoModel videoModelLJ;
        String key;
        String name = null;
        if (str == null || (videoModelLJ = AnonymousClass0732.LJ(str)) == null) {
            return null;
        }
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZIZ;
        if (C907870Zck.LIZJ(pluginProperty.LIZ().getKey())) {
            C289910BHu.LJ(pluginProperty, AnonymousClass0731.LIZ.LIZ());
        }
        VideoResolutionItem videoResolutionItemLIZ = pluginProperty.LIZ();
        PluginProperty<VideoResolutionItem> pluginProperty2 = AnonymousClass0731.LIZ;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, videoResolutionItemLIZ);
        Resolution[] supportResolutions = videoModelLJ.getSupportResolutions();
        if (videoResolutionItemLIZ != null) {
            name = videoResolutionItemLIZ.getName();
        }
        if (!TextUtils.isEmpty(name)) {
            if (supportResolutions != null) {
                for (Resolution resolution : supportResolutions) {
                    String string = resolution.toString(VideoRef.TYPE_VIDEO);
                    if (videoResolutionItemLIZ == null || (key = videoResolutionItemLIZ.getKey()) == null) {
                        key = "";
                    }
                    if (Intrinsics.areEqual(string, key)) {
                        return resolution;
                    }
                }
            }
            return C907870Zck.LIZ(supportResolutions, C442650HHg.LIZ());
        }
        return C907870Zck.LIZ(supportResolutions, C442650HHg.LIZ());
    }
}
