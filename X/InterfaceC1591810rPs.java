package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonElement;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0rPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1591810rPs {
    C07GU Ab();

    InterfaceC1162204Zt<Boolean> Bb();

    InterfaceC1162204Zt<Boolean> Cb();

    InterfaceC1616790s4A<Boolean> D8();

    InterfaceC1702406ep<InterfaceC1163104a2> Db();

    Room Eb();

    Boolean Fa();

    InterfaceC1162204Zt<Long> Fb();

    InterfaceC1162204Zt<Long> G2();

    InterfaceC1702406ep<WRDSManager> Ga();

    InterfaceC1162204Zt<Map<String, String>> Gb();

    InterfaceC1162204Zt<Boolean> H2();

    InterfaceC1162204Zt<Boolean> Ha();

    InterfaceC1162204Zt<Boolean> Hb();

    InterfaceC1702406ep<InterfaceC956410at2> Ia();

    InterfaceC1702406ep<ViewModel> Ib();

    InterfaceC1162204Zt<Boolean> Ja();

    InterfaceC1162204Zt<Boolean> Jb();

    InterfaceC1162204Zt<Boolean> Ka();

    InterfaceC1702406ep<DataCenter> Kb();

    Long LIZ();

    InterfaceC1162204Zt<Boolean> LJI();

    InterfaceC1702406ep<IMessageManager> LJIIL();

    Boolean LJJJJZI();

    Boolean LLFZ();

    InterfaceC1702406ep<C0CCE> LLIIZ();

    Boolean LLJJIJIIJIL();

    float LLLFF();

    InterfaceC1702406ep<C04NO> LLLFZ();

    InterfaceC1162204Zt<Boolean> LLLII();

    InterfaceC1702406ep<IMessageManager> La();

    InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> Lb();

    RoomContext Ma();

    InterfaceC1162704Zy<Integer> Mb();

    InterfaceC1702406ep<ViewModel> Na();

    InterfaceC1702406ep<InterfaceC1591830rPu> Nb();

    List Oa(byte[] bArr, long j);

    InterfaceC1162204Zt<C1625106Hu> Ob();

    InterfaceC1162704Zy<C06KW> Pa();

    Completable Pb();

    InterfaceC1162204Zt<Boolean> Qa();

    InterfaceC1702406ep<ViewModel> Qb();

    InterfaceC1162704Zy<WeakReference<ViewGroup>> Ra();

    void Rb(Boolean bool);

    Room Sa();

    Class<?> Sb();

    InterfaceC1162204Zt<Integer> Ta();

    InterfaceC1162704Zy<PadOrientation> U9();

    InterfaceC1162204Zt<Boolean> Ua();

    InterfaceC1162204Zt<String> Va();

    InterfaceC1162704Zy<C0A1M> Wa();

    InterfaceC1162704Zy<C06N3> Xa();

    InterfaceC1162204Zt<Boolean> Ya();

    InterfaceC1162204Zt<List<IBaseUser>> Za();

    InterfaceC1162204Zt<Long> ab();

    InterfaceC1162204Zt<Boolean> bb();

    JsonElement cb();

    InterfaceC1702406ep<IDynamicStrategyContext> db();

    InterfaceC1702406ep<C0C5F> eb();

    InterfaceC1702406ep<ViewModel> fb();

    InterfaceC1702406ep<ViewModel> g5();

    InterfaceC1162204Zt<Integer> gb();

    InterfaceC1162204Zt<Long> getCameraId();

    InterfaceC1162204Zt<Integer> getCleanMode();

    InterfaceC1702306eo<CompositeDisposable> getCompositeDisposable();

    Room getCurrentRoom();

    DataCenter getDataCenter();

    InterfaceC1162204Zt<Map<String, String>> getEnterRoomParams();

    InterfaceC1162704Zy<IRoom> getInteractionDataPrepared();

    InterfaceC1702306eo<LiveMode> getLiveMode();

    InterfaceC1702406ep<InterfaceC639450Ovs> getLiveStream();

    InterfaceC1162204Zt<IRoom> getRoom();

    InterfaceC1162704Zy<ITemplateContext> getTemplateContext();

    User getUser();

    InterfaceC1162204Zt<Boolean> h5();

    InterfaceC1162204Zt<Boolean> hb();

    InterfaceC1162204Zt<Boolean> i5();

    Map<String, String> ib();

    Boolean isAnchor();

    Boolean isMatchRoom();

    boolean isMediaRoom();

    InterfaceC1162204Zt<MutableLiveData<Boolean>> j5();

    boolean jb();

    InterfaceC1162204Zt<Map<String, String>> k5();

    InterfaceC1162204Zt<String> kb();

    InterfaceC1702406ep<C06MW> l5();

    InterfaceC1162204Zt<Boolean> lb();

    Boolean mb();

    InterfaceC1162204Zt<Boolean> nb();

    String ob();

    InterfaceC1702406ep<InterfaceC1618680s7D> oc();

    void pb();

    InterfaceC1162204Zt<C04W4> q9();

    LinkedList<BusinessConfigure> qb();

    InterfaceC1162704Zy<Rect> rb();

    ILivePlayerClient sb();

    InterfaceC1162204Zt<Boolean> tb();

    InterfaceC1162704Zy<InterfaceC1682106bY> ub();

    InterfaceC1702406ep<C06ZD> vb();

    InterfaceC1162204Zt<Boolean> wb();

    boolean x0();

    boolean x2();

    InterfaceC1162704Zy<C1783506ru> xb();

    InterfaceC1162204Zt<List<IBaseUser>> yb();

    boolean zb();
}
