package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.profile.event.EventHub;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.util.DressType;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.Map;

/* renamed from: X.0aqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC954850aqW {
    DataCenter Bc();

    Property<AbstractC1443570nYm<NewProfileUser>> Em();

    int En(Boolean bool);

    void Eu0(Observable<Object> observable);

    ProfileMonitor Fe();

    NewProfileUser I();

    IBaseUser L5();

    boolean LLIIIL();

    void Le(FragmentActivity fragmentActivity, boolean z);

    C955830as6 Qi();

    void R31();

    void Xa(FragmentActivity fragmentActivity, boolean z);

    boolean aa0();

    void ai(FragmentActivity fragmentActivity);

    Property<C955810as4> ao0();

    void bi(TrackArea trackArea, String str);

    void dismiss();

    EventHub getEventHub();

    InterfaceC955840as7 getRoom();

    UserProfileEvent ic();

    boolean isPad();

    void jb1(String str, Map<? extends String, String> map);

    ProfileMode lb();

    IImageModel nl(DressType dressType);

    NewProfileTrackUseCase ph();

    void sendLog(String str, Map<String, String> map, Object... objArr);

    NewProfileUser tn();

    String ug0();

    void wt(Context context, WhiteCategoryCert.SubCertInfo subCertInfo);

    void z10(Map<String, String> map);
}
