package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.google.gson.JsonElement;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.02KC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02KC extends C02KG {
    public final ArrayList<File> LIZJ;

    @Override // X.C02KG
    public final String LIZ() {
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
        StringBuilder sb = new StringBuilder();
        ArrayList<File> arrayList = this.LIZJ;
        if (arrayList != null) {
            Iterator<File> it = arrayList.iterator();
            zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = false;
            while (it.hasNext()) {
                File next = it.next();
                if (next.exists() && next.isFile()) {
                    zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(next);
                    sb.append(next);
                }
            }
        } else {
            zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = false;
        }
        return String.format("delete %s result %b", sb, Boolean.valueOf(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete));
    }

    public C02KC(Context context, JsonElement jsonElement, ArrayList<File> arrayList) {
        super(context, jsonElement);
        this.LIZJ = arrayList;
    }
}
