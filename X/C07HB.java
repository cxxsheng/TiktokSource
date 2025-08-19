package X;

import android.content.Context;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.castscreen.guide.PadAndPcGuideExpandType;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import java.util.List;

/* renamed from: X.07HB, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07HB extends C07HI {
    void AO0(long j, String str, String str2);

    Property<List<C07HE>> Em0();

    Property<C07HE> RS0();

    void Vf1(PadAndPcGuideExpandType padAndPcGuideExpandType);

    void Yk(Context context, RoomContext roomContext);

    void eW(long j, C07HG c07hg, String str);

    PropertyOwner getPanelTitle();

    PropertyOwner ld0();

    void prepare();

    void wo0(long j, String str, C2517009mv c2517009mv, String str2);

    PropertyOwner xz();
}
