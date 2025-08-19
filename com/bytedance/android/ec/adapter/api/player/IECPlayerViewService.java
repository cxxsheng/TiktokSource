package com.bytedance.android.ec.adapter.api.player;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes7.dex */
public interface IECPlayerViewService {
    IECPlayerView getPlayView(Context context, AttributeSet attributeSet, int i, String str, String str2, boolean z, boolean z2, RenderViewType renderViewType, Long l);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes16.dex */
    public static final class RenderViewType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RenderViewType[] $VALUES;
        public static final RenderViewType KEEP_TEXTURE_RENDER_VIEW;
        public static final RenderViewType SURFACE_VIEW;
        public static final RenderViewType TEXTURE_VIEW;

        public static EnumEntries<RenderViewType> getEntries() {
            return $ENTRIES;
        }

        public static RenderViewType[] values() {
            return (RenderViewType[]) $VALUES.clone();
        }

        static {
            RenderViewType renderViewType = new RenderViewType("TEXTURE_VIEW", 0);
            TEXTURE_VIEW = renderViewType;
            RenderViewType renderViewType2 = new RenderViewType("SURFACE_VIEW", 1);
            SURFACE_VIEW = renderViewType2;
            RenderViewType renderViewType3 = new RenderViewType("KEEP_TEXTURE_RENDER_VIEW", 2);
            KEEP_TEXTURE_RENDER_VIEW = renderViewType3;
            RenderViewType[] renderViewTypeArr = {renderViewType, renderViewType2, renderViewType3};
            $VALUES = renderViewTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(renderViewTypeArr);
        }

        public static RenderViewType valueOf(String str) {
            return (RenderViewType) Enum.valueOf(RenderViewType.class, str);
        }

        public RenderViewType(String str, int i) {
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ IECPlayerView getPlayView$default(IECPlayerViewService iECPlayerViewService, Context context, AttributeSet attributeSet, int i, String str, String str2, boolean z, boolean z2, RenderViewType renderViewType, Long l, int i2, Object obj) {
            RenderViewType renderViewType2 = renderViewType;
            boolean z3 = z;
            boolean z4 = z2;
            String str3 = str2;
            int i3 = i;
            AttributeSet attributeSet2 = attributeSet;
            if (obj == null) {
                Long l2 = null;
                if ((i2 & 2) != 0) {
                    attributeSet2 = null;
                }
                if ((i2 & 4) != 0) {
                    i3 = 0;
                }
                if ((i2 & 16) != 0) {
                    str3 = "";
                }
                if ((i2 & 32) != 0) {
                    z3 = false;
                }
                if ((i2 & 64) != 0) {
                    z4 = false;
                }
                if ((i2 & 128) != 0) {
                    renderViewType2 = null;
                }
                if ((i2 & 256) == 0) {
                    l2 = l;
                }
                return iECPlayerViewService.getPlayView(context, attributeSet2, i3, str, str3, z3, z4, renderViewType2, l2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPlayView");
        }
    }
}
