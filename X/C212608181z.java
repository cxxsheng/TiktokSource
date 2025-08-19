package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.message.TextPiece;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.im.MemberMessage.EffectConfig")
/* renamed from: X.181z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212608181z implements IMemberMessage.IEffectConfigBean {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("icon")
    public ImageModel LIZIZ;

    @SerializedName("text")
    public Text LIZJ;

    @SerializedName("avatar_pos")
    public int LIZLLL;

    @SerializedName("text_icon")
    public ImageModel LJ;

    @SerializedName("stay_time")
    public int LJFF;

    @SerializedName("anim_asset_id")
    public long LJI;

    @SerializedName("center_anim_asset_id")
    public long LJII;

    @IgnoreProtoFieldCheck
    @SerializedName("mp4_anim_asset_id")
    public long LJIIIIZZ;

    @SerializedName("badge")
    public ImageModel LJIIIZ;

    @SerializedName("text_icon_overlay")
    public ImageModel LJIIJ;

    @SerializedName("animated_badge")
    public ImageModel LJIIJJI;

    @SerializedName("has_sweep_light")
    public boolean LJIIL;

    @SerializedName("dynamic_image")
    public ImageModel LJIILIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LJIILJJIL;

    @SerializedName("priority")
    public long LJIILL;

    @SerializedName("max_wait_time")
    public long LJIILLIIL;

    @SerializedName("dress_id")
    public String LJIIZILJ;

    @SerializedName("alignment")
    public long LJIJ;

    @SerializedName("alignment_offset")
    public long LJIJI;

    @SerializedName("effect_scene")
    public String LJIJJ;

    @SerializedName("piece_values")
    public Map<String, TextPiece> LJIJJLI;

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getAlignment() {
        return this.LJIJ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getAlignmentOffset() {
        return this.LJIJI;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getAnimAssetId() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final int getAvatarPos() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getCenterAnimAssetId() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getCenterMP4AnimAssetId() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final String getDressId() {
        return this.LJIIZILJ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final IImageModel getDynamicImage() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final Map<String, String> getExtra() {
        return this.LJIILJJIL;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final IImageModel getIcon() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getRemotePriority() {
        return this.LJIILL;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final int getStayTime() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final IText getText() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final IImageModel getTextIcon() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final IImageModel getTextIconOverlay() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final Map<String, TextPiece> getTextValueOverrides() {
        return this.LJIJJLI;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final int getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final long getValidTime() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final boolean hasSweepLight() {
        return this.LJIIL;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final IImageModel getAnimatedBadge() {
        ImageModel imageModel = this.LJIIJJI;
        if (imageModel != null && !Lists.isEmpty(imageModel.getUrls())) {
            return this.LJIIJJI;
        }
        return this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectConfigBean{type=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", textKey=");
        sb.append(this.LIZJ);
        sb.append(", avatarPos=");
        sb.append(this.LIZLLL);
        sb.append(", textIcon=");
        sb.append(this.LJ);
        sb.append(", stayTime=");
        sb.append(this.LJFF);
        sb.append(", animAssetId=");
        sb.append(this.LJI);
        sb.append(", centerAnimAssetId=");
        sb.append(this.LJII);
        sb.append(", badge=");
        sb.append(this.LJIIIZ);
        sb.append(", textIconOverlay=");
        sb.append(this.LJIIJ);
        sb.append(", animatedBadge=");
        sb.append(this.LJIIJJI);
        sb.append(", hasSweepLight=");
        sb.append(this.LJIIL);
        sb.append(", dynamicImage=");
        sb.append(this.LJIILIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setAlignment(long j) {
        this.LJIJ = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setAlignmentOffset(long j) {
        this.LJIJI = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setAnimAssetId(long j) {
        this.LJI = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setAvatarPos(int i) {
        this.LIZLLL = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setCenterAnimAssetId(long j) {
        this.LJII = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setCenterMP4AnimAssetId(long j) {
        this.LJIIIIZZ = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setType(int i) {
        this.LIZ = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setDynamicImage(IImageModel iImageModel) {
        this.LJIILIIL = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setIcon(IImageModel iImageModel) {
        this.LIZIZ = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setTextIcon(IImageModel iImageModel) {
        this.LJ = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.livesdk.message.model.IMemberMessage.IEffectConfigBean
    public final void setTextIconOverlay(IImageModel iImageModel) {
        this.LJIIJ = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }
}
