package com.bytedance.android.anniex.ability.service;

import android.app.Activity;
import com.bytedance.android.anniex.base.service.IAnnieXService;

/* loaded from: classes5.dex */
public interface IAnnieXCustomActivityService extends IAnnieXService {
    Class<? extends Activity> LJJIFFI(String str);

    IAnnieXActivityResult outerOnActivityResult();
}
