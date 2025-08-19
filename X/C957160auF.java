package X;

import com.bytedance.android.live.base.model.user.ProfileSetting;
import com.bytedance.android.live.base.model.user.ProfileSetting__ProtoDecoder;
import com.bytedance.android.live.base.model.user.ProfileStyleTemplate;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957160auF {
    public static ProfileSetting LIZ(FlexDataNode dataNode) {
        List<ProfileStyleTemplate> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileSetting profileSetting = new ProfileSetting();
        ProfileSetting__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileSetting__ProtoDecoder.meta_show_setting;
        if (dataNode.contains(interfaceC21252217zR)) {
            profileSetting.showSetting = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR2 = ProfileSetting__ProtoDecoder.meta_style_template;
        if (dataNode.contains(interfaceC21252217zR2)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR2);
        } else {
            if (profileSetting.styleTemplates == null) {
                arrayList = new ArrayList<>();
            }
            return profileSetting;
        }
        profileSetting.styleTemplates = arrayList;
        return profileSetting;
    }
}
