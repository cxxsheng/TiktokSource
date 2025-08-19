package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589790rMc extends C1589710rMU {
    public final Integer LJII;
    public long LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1589790rMc(IRoom room, C1589830rMg widget, boolean z, int i) {
        super(room, widget, z, i);
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJII = new SettingKey<Integer>() { // from class: X.04Ve
            {
                Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
            }
        }.getValue();
        this.LJIIIIZZ = -1L;
    }
}
