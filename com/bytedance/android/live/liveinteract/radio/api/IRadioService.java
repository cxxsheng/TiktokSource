package com.bytedance.android.live.liveinteract.radio.api;

import X.InterfaceC1574005zD;
import X.InterfaceC278680ApL;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;

/* loaded from: classes52.dex */
public interface IRadioService extends IService {
    boolean canConvert2VoiceLiveTheme(Bundle bundle);

    Bundle convertVoiceLT2Bundle(IVoiceLiveTheme iVoiceLiveTheme);

    InterfaceC278680ApL createRadioBundleInserter();

    InterfaceC1574005zD createRadioWidget();

    int getRadioWidgetXmlRes();
}
