package X;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import kotlin.Deprecated;

/* renamed from: X.1Gj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2344361Gj1 {
    void LIZ(IExternalButton iExternalButton);

    void LIZIZ(InterfaceC1721506hu interfaceC1721506hu, InterfaceC15989067s interfaceC15989067s);

    void LIZJ(InterfaceC1721506hu interfaceC1721506hu, InterfaceC15989067s interfaceC15989067s);

    void LIZLLL(IExternalButton iExternalButton);

    void LJ(IExternalButton iExternalButton, InterfaceC15989067s interfaceC15989067s);

    void LJFF(IExternalButton iExternalButton);

    void LJI(NewToolbarButtonConstants newToolbarButtonConstants, ToolbarComponentCheckInterface toolbarComponentCheckInterface);

    IExternalViewGroup LJII();

    void LJIIIIZZ(IExternalButton iExternalButton, InterfaceC15989067s interfaceC15989067s);

    <M> void LJIIIZ(IExternalIconModel<M> iExternalIconModel);

    String getToolbarButtonNames();

    @Deprecated(message = "历史优惠券, 大概率不会再迭代了")
    void loadLegacyModel();

    void requestDismiss(InterfaceC1721506hu interfaceC1721506hu);

    void requestShow(InterfaceC1721506hu interfaceC1721506hu);
}
