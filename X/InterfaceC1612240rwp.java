package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0rwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1612240rwp {
    InterfaceC1612480rxD LIZ();

    boolean LIZIZ();

    LifecycleOwner LIZLLL();

    IImageModel getAvatarThumb();

    Context getContext();

    DataCenter getDataCenter();

    Fragment getFragment();

    String getName();

    IRoom getRoom();

    C1627510sLS getRoomContext();

    boolean isAnchor();

    boolean isPortrait();

    boolean isViewValid();
}
