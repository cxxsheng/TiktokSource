package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838810xqG {
    public static final C1838810xqG LIZIZ = new C1838810xqG();
    public final Keva LIZ = Keva.getRepo("last_share_user_keva");

    public final String LIZ() {
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("keva_user_head_url");
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final String LIZIZ() {
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("keva_user_id");
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public final void LIZLLL(String str) {
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("keva_user_head_url");
        keva.storeString(StringBuilderCache.release(sb), str);
    }

    public final void LJ(boolean z) {
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("keva_new_group_chat_avatar");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    public final IMContact LJFF(List<? extends IMContact> contactList) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        int i = 0;
        for (IMContact iMContact : contactList) {
            if (i < 15) {
                if (TextUtils.equals(C1838820xqH.LIZ(iMContact), LIZIZ())) {
                    if (iMContact != null) {
                        LIZJ(iMContact);
                    }
                    return iMContact;
                }
                i++;
            } else {
                return null;
            }
        }
        return null;
    }

    public final void LIZJ(IMContact contact) {
        String str;
        Intrinsics.checkNotNullParameter(contact, "contact");
        String strLIZ = C1838820xqH.LIZ(contact);
        String strLIZ2 = C0FQE.LIZ();
        strLIZ2.toString();
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ2);
        sb.append("keva_user_id");
        keva.storeString(StringBuilderCache.release(sb), strLIZ);
        if (contact.getDisplayAvatar() != null && C619602Nb.LIZIZ(contact.getDisplayAvatar().getUrlList())) {
            List<String> urlList = contact.getDisplayAvatar().getUrlList();
            if (urlList == null || (str = urlList.get(0)) == null) {
                str = "";
            }
            LIZLLL(str);
            LJ(C1838770xqC.LJIIIIZZ(contact));
        }
    }
}
