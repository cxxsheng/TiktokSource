package com.bytedance.android.ec.host.api.hybrid;

import X.C595600NHn;
import X.C595690NHw;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.Map;

/* loaded from: classes7.dex */
public interface IECAnnieXHostService {
    C595690NHw LIZ(Context context, String str, Map map, ViewGroup viewGroup, Lifecycle lifecycle, String str2, Map map2);

    boolean LIZIZ();

    boolean LIZJ();

    void LIZLLL(String str, AnnieXWebKit annieXWebKit);

    boolean LJ();

    String LJFF();

    Map LJI(KitType kitType, Uri uri);

    C595600NHn LJII(Context context, String str, Map map, ViewGroup viewGroup, Map map2);

    String buildWebModelAsync(String str);

    IECAnnieXComponent createAnnieXWebComponent(Context context, String str, Map<String, ? extends Object> map, ViewGroup viewGroup, IECLiveHybridCallback iECLiveHybridCallback, String str2, Map<String, String> map2);

    void createAnnieXWebComponentAsync(Context context, String str);
}
