package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0ANY;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.liveinteract.multianchor.model.ILinkmicBadge;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.liveinteract.multianchor.model.IVoiceWave;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class MicDress extends FlexModelBase<IMicDress> implements IMicDress {

    @SerializedName("badge")
    public LinkmicBadge badge;

    @SerializedName("customized_random_emoji")
    public C0ANY linkmicCustomizedRandomEmoji;

    @SerializedName("voice_wave")
    public VoiceWave voiceWave;

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class LinkmicBadge extends FlexModelBase<ILinkmicBadge> implements ILinkmicBadge {

        @SerializedName("dress_id")
        public String dressId;

        @SerializedName("show_type")
        public int showType;

        @Override // com.bytedance.android.liveinteract.multianchor.model.ILinkmicBadge
        public String getDressId() {
            return this.dressId;
        }

        @Override // com.bytedance.android.liveinteract.multianchor.model.ILinkmicBadge
        public int getShowType() {
            return this.showType;
        }

        public LinkmicBadge() {
            super(ILinkmicBadge.class);
            this.showType = LinkmicBadgeShowType.NormalDisplay.value;
        }

        public enum LinkmicBadgeShowType {
            NormalDisplay(0),
            DisplayFirst(1);

            public final int value;

            public LinkmicBadgeShowType fromValue(int i) {
                for (LinkmicBadgeShowType linkmicBadgeShowType : values()) {
                    if (linkmicBadgeShowType.value == i) {
                        return linkmicBadgeShowType;
                    }
                }
                return NormalDisplay;
            }

            LinkmicBadgeShowType(int i) {
                this.value = i;
            }
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class VoiceWave extends FlexModelBase<IVoiceWave> implements IVoiceWave {

        @SerializedName("dress_id")
        public String dressId;

        @SerializedName("high_img")
        public IImageModel highImg;

        @SerializedName("low_img")
        public IImageModel lowImg;

        @SerializedName("medium_img")
        public IImageModel mediumImg;

        @Override // com.bytedance.android.liveinteract.multianchor.model.IVoiceWave
        public String getDressId() {
            return this.dressId;
        }

        @Override // com.bytedance.android.liveinteract.multianchor.model.IVoiceWave
        public IImageModel getHighImg() {
            return this.highImg;
        }

        @Override // com.bytedance.android.liveinteract.multianchor.model.IVoiceWave
        public IImageModel getLowImg() {
            return this.lowImg;
        }

        @Override // com.bytedance.android.liveinteract.multianchor.model.IVoiceWave
        public IImageModel getMediumImg() {
            return this.mediumImg;
        }

        public VoiceWave() {
            super(IVoiceWave.class);
        }

        public IImageModel getAnimByState(int i) {
            if (i == 1) {
                return this.lowImg;
            }
            if (i == 2) {
                return this.mediumImg;
            }
            return this.highImg;
        }

        public String getAnimUrlByState(int i) {
            if (i == 1) {
                IImageModel iImageModel = this.lowImg;
                if (iImageModel != null && !iImageModel.getUrls().isEmpty()) {
                    return this.lowImg.getUrls().get(0);
                }
                return null;
            }
            if (i == 2) {
                IImageModel iImageModel2 = this.mediumImg;
                if (iImageModel2 != null && !iImageModel2.getUrls().isEmpty()) {
                    return this.mediumImg.getUrls().get(0);
                }
                return null;
            }
            IImageModel iImageModel3 = this.highImg;
            if (iImageModel3 != null && !iImageModel3.getUrls().isEmpty()) {
                return this.highImg.getUrls().get(0);
            }
            return null;
        }
    }

    @Override // com.bytedance.android.liveinteract.multianchor.model.IMicDress
    public ILinkmicBadge getBadge() {
        return this.badge;
    }

    @Override // com.bytedance.android.liveinteract.multianchor.model.IMicDress
    public IVoiceWave getVoiceWave() {
        return this.voiceWave;
    }

    public MicDress() {
        super(IMicDress.class);
    }

    public boolean isEqual(MicDress micDress) {
        VoiceWave voiceWave;
        VoiceWave voiceWave2;
        if (micDress == null || (voiceWave = this.voiceWave) == null || (voiceWave2 = micDress.voiceWave) == null) {
            return false;
        }
        return TextUtils.equals(voiceWave.dressId, voiceWave2.dressId);
    }
}
