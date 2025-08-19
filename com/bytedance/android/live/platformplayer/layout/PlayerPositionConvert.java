package com.bytedance.android.live.platformplayer.layout;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class PlayerPositionConvert {
    public static final PlayerPositionConvert INSTANCE = new PlayerPositionConvert();

    public final ILivePlayerPosition parsePosition(String str) {
        if (str != null) {
            final JsonObject object = JsonUtil.parseObject(str);
            return new ILivePlayerPosition(object) { // from class: X.0QBV
                public int LIZ;
                public int LIZIZ;
                public int LIZJ;
                public int LIZLLL;
                public int LJ;
                public int LJFF;
                public float LJI;
                public float LJII;
                public float LJIIIIZZ;
                public float LJIIIZ;
                public int LJIIJ;
                public int LJIIJJI;
                public C903150ZOk LJIIL;

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void requestLayout(String from) {
                    Intrinsics.checkNotNullParameter(from, "from");
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getBottom() {
                    return this.LJ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final C903150ZOk getDisplayRatio() {
                    return this.LJIIL;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getGravity() {
                    return this.LJIIJ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getHeight() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getLeft() {
                    return this.LIZLLL;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getRight() {
                    return this.LJFF;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getScaleType() {
                    return this.LJIIJJI;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final float getScaleX() {
                    return this.LJIIIIZZ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final float getScaleY() {
                    return this.LJIIIZ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getTop() {
                    return this.LIZJ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final float getTranslationX() {
                    return this.LJI;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final float getTranslationY() {
                    return this.LJII;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final int getWidth() {
                    return this.LIZ;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setBottom(int i) {
                    this.LJ = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setDisplayRatio(C903150ZOk c903150ZOk) {
                    this.LJIIL = c903150ZOk;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setGravity(int i) {
                    this.LJIIJ = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setHeight(int i) {
                    this.LIZIZ = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setLeft(int i) {
                    this.LIZLLL = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setRight(int i) {
                    this.LJFF = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setScaleType(int i) {
                    this.LJIIJJI = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setScaleX(float f) {
                    this.LJIIIIZZ = f;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setScaleY(float f) {
                    this.LJIIIZ = f;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setTop(int i) {
                    this.LIZJ = i;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setTranslationX(float f) {
                    this.LJI = f;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setTranslationY(float f) {
                    this.LJII = f;
                }

                @Override // com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition
                public final void setWidth(int i) {
                    this.LIZ = i;
                }

                {
                    this.LIZ = object.get("width").getAsInt();
                    this.LIZIZ = object.get("height").getAsInt();
                    this.LIZJ = object.get("top").getAsInt();
                    this.LIZLLL = object.get("left").getAsInt();
                    this.LJ = object.get("bottom").getAsInt();
                    this.LJFF = object.get("right").getAsInt();
                    this.LJI = object.get("translationX").getAsFloat();
                    this.LJII = object.get("translationY").getAsFloat();
                    this.LJIIIIZZ = object.get("scaleX").getAsFloat();
                    this.LJIIIZ = object.get("scaleY").getAsFloat();
                    this.LJIIJ = object.get("gravity").getAsInt();
                    this.LJIIJJI = object.get("scaleType").getAsInt();
                }
            };
        }
        return null;
    }

    public static String LIZ(ILivePlayerPosition position) throws JSONException {
        Intrinsics.checkNotNullParameter(position, "position");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", position.getWidth());
        jSONObject.put("height", position.getHeight());
        jSONObject.put("top", position.getTop());
        jSONObject.put("left", position.getLeft());
        jSONObject.put("bottom", position.getBottom());
        jSONObject.put("right", position.getRight());
        jSONObject.put("translationX", Float.valueOf(position.getTranslationX()));
        jSONObject.put("translationY", Float.valueOf(position.getTranslationY()));
        jSONObject.put("scaleX", Float.valueOf(position.getScaleX()));
        jSONObject.put("scaleY", Float.valueOf(position.getScaleY()));
        jSONObject.put("gravity", position.getGravity());
        jSONObject.put("scaleType", position.getScaleType());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
