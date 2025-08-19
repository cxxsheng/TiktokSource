package com.bytedance.android.livehostapi.business.depend.xplay;

import java.util.List;

/* loaded from: classes35.dex */
public interface IXplayPlayerCallback extends IXplayInstanceCallback {
    void onCloudPlayerList(List<String> list);

    void onError(String str, String str2);

    void onInitFail(int i, String str);

    void onInitSuccess();

    void onPlayEvent(PlayerEvent playerEvent);

    void onPlayFail(int i, String str);

    void onPlaySuccess();
}
