package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command;

import X.AbstractC1128204Mr;
import android.text.Spannable;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class IconBubbleCommand extends AbstractC1128204Mr {
    public static final Companion LJIILJJIL = new Companion();
    public final String LIZ;
    public final IText LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final IImageModel LJ;
    public final IImageModel LJFF;
    public final int LJI;
    public final int LJII;
    public Map<String, String> LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final IImageModel LJIIJJI;
    public final IImageModel LJIIL;
    public Spannable LJIILIIL;

    public final IImageModel getIcon() {
        return this.LJIIJJI;
    }

    public final IImageModel getLandingIcon() {
        return this.LJIIL;
    }

    public final String getTitle() {
        return this.LJIIJ;
    }

    public static final class Companion {

        public static final class Builder {
            public final String LIZ;
            public int LIZIZ;
            public final Map<String, String> LIZJ;
            public final int LIZLLL;

            public Builder() {
                this.LIZIZ = 5;
                this.LIZJ = new LinkedHashMap();
                this.LIZLLL = 1;
            }

            public final IconBubbleCommand build() {
                return new IconBubbleCommand(this.LIZ, null, null, this.LIZIZ, null, null, 0, 0, this.LIZJ, this.LIZLLL, null, null, null);
            }

            public final Builder duration(int i) {
                this.LIZIZ = i;
                return this;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public Builder(String plainText) {
                this();
                Intrinsics.checkNotNullParameter(plainText, "plainText");
                this.LIZ = plainText;
            }
        }

        public final Builder builder(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return new Builder(content);
        }

        public static IconBubbleCommand LIZ(String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new IconBubbleCommand(text, null, null, 5, null, null, 0, 0, MapsKt__MapsKt.emptyMap(), 1, null, null, null);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconBubbleCommand(scheme=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", actionType=");
        sb.append(this.LJI);
        sb.append(", messageType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public IconBubbleCommand(String str, IText iText, String str2, int i, IImageModel iImageModel, IImageModel iImageModel2, int i2, int i3, Map<String, String> map, int i4, String str3, IImageModel iImageModel3, IImageModel iImageModel4) {
        this.LIZ = str;
        this.LIZIZ = iText;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = iImageModel;
        this.LJFF = iImageModel2;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = map;
        this.LJIIIZ = i4;
        this.LJIIJ = str3;
        this.LJIIJJI = iImageModel3;
        this.LJIIL = iImageModel4;
    }
}
