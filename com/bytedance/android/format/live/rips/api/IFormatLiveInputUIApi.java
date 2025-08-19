package com.bytedance.android.format.live.rips.api;

import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveInputUIApi extends ExposeApi {
    void changeToVoice();

    CharSequence getSoftInputBufferContent();

    void setSoftInputBufferContent(CharSequence charSequence);
}
