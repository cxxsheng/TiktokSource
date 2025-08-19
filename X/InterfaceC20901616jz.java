package X;

import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16jz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20901616jz extends InterfaceC20901816k1 {
    PublishSubject<C405730Fom> LJJIII();

    AnchorLinkUserCenterV2 LJJLJLI();

    InterfaceC20888916hw LLJJIJIL();

    InterfaceC20897816jN LLLIIIIL();

    Boolean LLLLIILL();

    boolean LLLLLL();

    String LLZLL();

    NextLiveData<C20977616wF> W1();

    Disposable f(Function1<? super C0QFA, Unit> function1);

    long getChannelID();

    InterfaceC20921516nC getCommonService();

    IRoom getRoom();

    long getRoomID();

    int getScene();

    InterfaceC20968816up n0();

    InterfaceC20896516jA y();
}
