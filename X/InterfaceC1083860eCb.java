package X;

import android.content.Context;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.socialpanel.viewmodel.SocialActionsPanelVM;
import java.util.List;

/* renamed from: X.0eCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1083860eCb {
    void closePanel();

    void contactClickedAtPosition(Rect rect);

    InterfaceC549260LZh getActionListener();

    InterfaceC1428605bl getChannelListener();

    InterfaceC1083010eBE getContactSelectListener();

    Context getContext();

    SocialActionsPanelVM getViewModel();

    void insertActions(List<? extends InterfaceC549240LZf> list);

    void insertDanSettingActions(List<? extends InterfaceC549240LZf> list);

    boolean isIMContactSelected(IMContact iMContact);

    void onActionBarReady(InterfaceC1083850eCa interfaceC1083850eCa);

    void removeActions(List<? extends InterfaceC549240LZf> list);
}
