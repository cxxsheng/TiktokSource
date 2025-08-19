package com.bytedance.android.live.liveinteract.radio.impl;

import X.C0Q7A;
import X.C299180BhJ;
import X.InterfaceC1574005zD;
import X.InterfaceC278680ApL;
import android.os.Bundle;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.liveinteract.radio.api.IRadioService;
import com.bytedance.android.livesdkapi.depend.live.IMiddlewareLiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class RadioService implements IRadioService {
    @Override // com.bytedance.android.live.liveinteract.radio.api.IRadioService
    public int getRadioWidgetXmlRes() {
        return R.layout.__res_0x7f0d4289;
    }

    @Override // com.bytedance.android.live.liveinteract.radio.api.IRadioService
    public InterfaceC278680ApL createRadioBundleInserter() {
        return new InterfaceC278680ApL() { // from class: X.0ApM
            public Map<String, ? extends IMiddlewareLiveRoomPlayFragment> LIZ;

            @Override // X.InterfaceC278680ApL
            public final void LIZ(RenamedArrayMap renamedArrayMap) {
                this.LIZ = renamedArrayMap;
            }

            @Override // X.InterfaceC278680ApL
            public final void LIZIZ(VoiceLiveTheme voiceLiveTheme, Bundle bundle) {
                Fragment fragment;
                Bundle arguments;
                Intrinsics.checkNotNullParameter(voiceLiveTheme, "voiceLiveTheme");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Map<String, ? extends IMiddlewareLiveRoomPlayFragment> map = this.LIZ;
                if (map != null) {
                    long j = bundle.getLong("live.intent.extra.ROOM_ID", -1L);
                    boolean z = bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
                    String strValueOf = String.valueOf(j);
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strValueOf);
                        sb.append("_pseudo");
                        strValueOf = StringBuilderCache.release(sb);
                    }
                    IMiddlewareLiveRoomPlayFragment iMiddlewareLiveRoomPlayFragment = map.get(strValueOf);
                    if (iMiddlewareLiveRoomPlayFragment != null && (fragment = iMiddlewareLiveRoomPlayFragment.getFragment()) != null && (arguments = fragment.getArguments()) != null && !C299180BhJ.LIZ(arguments)) {
                        arguments.putAll(C299180BhJ.LIZJ(voiceLiveTheme));
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.radio.api.IRadioService
    public InterfaceC1574005zD createRadioWidget() {
        return new C0Q7A();
    }

    @Override // com.bytedance.android.live.liveinteract.radio.api.IRadioService
    public boolean canConvert2VoiceLiveTheme(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return C299180BhJ.LIZ(bundle);
    }

    @Override // com.bytedance.android.live.liveinteract.radio.api.IRadioService
    public Bundle convertVoiceLT2Bundle(IVoiceLiveTheme voiceLiveTheme) {
        Intrinsics.checkNotNullParameter(voiceLiveTheme, "voiceLiveTheme");
        return C299180BhJ.LIZJ(voiceLiveTheme);
    }
}
