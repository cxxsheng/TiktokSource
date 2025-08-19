package X;

import com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar;
import com.bytedance.android.livesdk.message.model.ICarnivalTouchMessage;
import com.bytedance.android.livesdk.message.model.IComboTrayInfo;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;

/* renamed from: X.0suy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1649530suy extends C07VH {
    PublishSubject<C21230317vu> H01();

    ICarnivalTouchMessage IG0();

    PublishSubject NN();

    PublishSubject<C21230317vu> bw();

    IComboTrayInfo getComboTrayInfo();

    IGiftPanelTopBar getGiftPanelTopBar();

    String getScene();

    PublishSubject<String> ou();

    PublishSubject q61();

    PublishSubject<Unit> xv();
}
