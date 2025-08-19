package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;

/* renamed from: X.0cvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1034680cvH {
    void checkAndShare(boolean z, IMContact iMContact, int i);

    boolean onContactSelect(IMContact iMContact, boolean z, int i);

    void onDefaultContactSelect(List<IMContact> list);

    void onLoadComplete(List<IMContact> list);

    void onRemoveContact(IMContact iMContact);

    void sendSharePackage(IMContact iMContact);

    void showFastReplyFragment(IMContact iMContact);
}
