package X;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.List;

/* renamed from: X.05tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1540405tn extends InterfaceC1445020nb7 {
    Bundle D70();

    Property<Boolean> DX();

    PropertyOwner IL();

    boolean LP0();

    C04R9 MN();

    boolean Pr0();

    boolean Qj0();

    List<View.OnTouchListener> Tm0();

    List<DialogInterface.OnKeyListener> ak();

    Object ci0();

    FragmentManager getChildFragmentManager();

    Fragment getFragment();

    LiveMode getLiveMode();

    InterfaceC639450Ovs getLiveStream();

    InterfaceC316240CLb getLiveVideoClientFactory();

    RadioStateCallback getRadioStateCallback();

    Room getRoom();

    EnterRoomExtra getRoomExtra();

    FragmentActivity ii();

    boolean isAudienceLandscape();

    boolean isAudiencePortrait();

    boolean isNestedOutside();

    boolean isPortrait();

    Object jQ();

    InterfaceC1558805wl oR();

    FragmentManager ox();

    AbstractC1554105w0 tk0();
}
