package com.bytedance.android.bst.api;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public final class BstBindItem {
    public BaseBstModel LIZ;
    public Object LIZIZ;
    public BtmItemBuilder LIZJ;
    public final ArrayList<BstEventInterceptor> LIZLLL = new ArrayList<>();
    public final Map<String, BcmParams> LJ = new LinkedHashMap();
    public int LJFF = -1;
    public final List<String> LJI = new ArrayList();
    public final View LJII;
    public final String LJIIIIZZ;

    public BstBindItem(View view, String str) {
        this.LJII = view;
        this.LJIIIIZZ = str;
    }
}
