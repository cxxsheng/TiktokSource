package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;

@SettingsKey("social_camera_follow_shoot_enter_from_white_list")
/* renamed from: X.02Ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C597002Ej {

    @Group(isDefault = true, value = "默认值")
    public static final String[] LIZ;

    static {
        List mutableList = ArraysKt___ArraysKt.toMutableList(ISocialCameraFollowShootService.EnterFrom.values());
        mutableList.remove(ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL_FEED);
        mutableList.remove(ISocialCameraFollowShootService.EnterFrom.TRENDS_DETAIL);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            arrayList.add(((ISocialCameraFollowShootService.EnterFrom) it.next()).getValue());
        }
        LIZ = (String[]) arrayList.toArray(new String[0]);
    }
}
