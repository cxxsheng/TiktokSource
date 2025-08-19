package X;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.07JV, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07JV {
    InterfaceC1162204Zt<Boolean> H2();

    InterfaceC1162204Zt<Boolean> Ha();

    ViewModel LIZ();

    InterfaceC1162204Zt<Integer> LIZIZ();

    InterfaceC1162704Zy<?> LIZJ();

    InterfaceC1702406ep<Long> LIZLLL();

    InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> LJFF();

    InterfaceC1162204Zt<Boolean> LJI();

    InterfaceC1162704Zy<PadOrientation> LJII();

    InterfaceC1702406ep<ViewModel> LJIIIIZZ();

    InterfaceC1702406ep<Object> LJIIIZ();

    C1520605qb LJIIJ();

    boolean LJIIJJI();

    InterfaceC1162704Zy<C06KF> LJIILIIL();

    InterfaceC1162704Zy<JsonObject> LJIILJJIL();

    InterfaceC1162204Zt<Integer> LJIILL();

    InterfaceC1162704Zy<Long> LJIILLIIL();

    InterfaceC1162704Zy<InterfaceC1144304Sw<GestureDetector.SimpleOnGestureListener>> LJIIZILJ();

    boolean LJIJ();

    Room LJIJI();

    InterfaceC1162204Zt<Boolean> LJIJJ();

    InterfaceC1162204Zt<Boolean> LJIL();

    InterfaceC1162204Zt<C04W4> LJJ();

    InterfaceC1607800rpf LJJI();

    WRDSManager LJJIFFI();

    InterfaceC1702406ep<IMessageManager> LJJII();

    InterfaceC1162704Zy<Rect> LJJIIJ();

    InterfaceC1702406ep<?> LJJIIJZLJL();

    InterfaceC1162204Zt<Long> LJJIIZ();

    InterfaceC1162204Zt<Boolean> LJJIIZI();

    InterfaceC1702406ep<Unit> LJJIJIIJI();

    InterfaceC1162704Zy<InterfaceC1144304Sw<LayerConfig>> LJJIJIIJIL();

    User LJJIJIL();

    InterfaceC1162704Zy<InterfaceC1144304Sw<Function1<MotionEvent, Unit>>> LJJIJL();

    InterfaceC1162204Zt<Boolean> LJJIJLIJ();

    InterfaceC1162204Zt<Boolean> LJJIL();

    InterfaceC1702406ep<InterfaceC1163104a2> LJJIZ();

    InterfaceC1162704Zy<JsonObject> LJJJ();

    boolean LJJJI();

    InterfaceC1162204Zt<String> LJJJIL();

    InterfaceC1702406ep<C0APP> LJJJJ();

    InterfaceC1162704Zy<JsonObject> LJJJJI();

    InterfaceC1162704Zy<RecyclableWidgetManager> LJJJJIZL();

    float LJJJJJ();

    InterfaceC1162204Zt<Integer> LJJJJJL();

    InterfaceC1162204Zt<Long> LJJJJL();

    InterfaceC1162704Zy<InterfaceC1682106bY> LJJJJLI();

    InterfaceC1162204Zt<Boolean> LJJJJLL();

    InterfaceC1616790s4A<Boolean> LJJJJZ();

    boolean LJJJJZI();

    long LJJJLIIL();

    InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> LJJJLL();

    Boolean LLJJIJIIJIL();

    InterfaceC1162204Zt<Long> cameraId();

    InterfaceC1162204Zt<MutableLiveData<Boolean>> j5();

    InterfaceC1702306eo<Boolean> l6();

    IRoom room();
}
