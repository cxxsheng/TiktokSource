package X;

import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TLH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TLH {
    public static final DynamicLayout LIZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext instanceof CreationData) {
            return CreationReviewerExtKt.LJJJJIZL((CreationData) baseShortVideoContext);
        }
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return VideoPublishEditModelExtKt.LJJIIZ((VideoPublishEditModel) baseShortVideoContext);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final C0TG1 LIZIZ(final BaseShortVideoContext baseShortVideoContext) {
        DynamicLayout dynamicLayoutLIZ;
        String pageID;
        if (baseShortVideoContext != null && (dynamicLayoutLIZ = LIZ(baseShortVideoContext)) != null && (pageID = dynamicLayoutLIZ.getPageID()) != null) {
            switch (pageID.hashCode()) {
                case -1719753974:
                    if (!pageID.equals("thirdShareWithoutLink")) {
                        return null;
                    }
                    return new C0TG1(baseShortVideoContext) { // from class: X.0TLI
                        public final DynamicLayout LIZ;

                        @Override // X.C0TG1
                        public final String LIZIZ() {
                            TextView textView;
                            String content;
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout == null || (textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) == null || (content = textView.getContent()) == null || !(!StringsKt__StringsKt.isBlank(content))) {
                                return null;
                            }
                            return content;
                        }

                        @Override // X.C0TG1
                        public final List<C2065407wH> LIZ() {
                            TextView textView;
                            String content;
                            TextView textView2;
                            String content2;
                            TextView textView3;
                            String content3;
                            TextView textView4;
                            String content4;
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout != null && (textView4 = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) != null && (content4 = textView4.getContent()) != null && (!StringsKt__StringsKt.isBlank(content4))) {
                                arrayList2.add(content4);
                            }
                            DynamicLayout dynamicLayout2 = this.LIZ;
                            if (dynamicLayout2 != null && (textView3 = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout2, "titleText")) != null && (content3 = textView3.getContent()) != null && (!StringsKt__StringsKt.isBlank(content3))) {
                                arrayList2.add(content3);
                            }
                            DynamicLayout dynamicLayout3 = this.LIZ;
                            if (dynamicLayout3 != null && (textView2 = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout3, "subtitleText")) != null && (content2 = textView2.getContent()) != null && (!StringsKt__StringsKt.isBlank(content2))) {
                                arrayList2.add(content2);
                            }
                            DynamicLayout dynamicLayout4 = this.LIZ;
                            if (dynamicLayout4 != null && (textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout4, "sourceFromText")) != null && (content = textView.getContent()) != null && (!StringsKt__StringsKt.isBlank(content))) {
                                arrayList2.add(content);
                            }
                            arrayList.add(new C2065407wH(35, arrayList2));
                            return arrayList;
                        }

                        {
                            Intrinsics.checkNotNullParameter(baseShortVideoContext, "data");
                            this.LIZ = C0TLH.LIZ(baseShortVideoContext);
                        }
                    };
                case -1611673064:
                    if (!pageID.equals("thirdShareGestureWithUrl")) {
                        return null;
                    }
                    return new C0TG1(baseShortVideoContext) { // from class: X.0TLI
                        public final DynamicLayout LIZ;

                        @Override // X.C0TG1
                        public final String LIZIZ() {
                            TextView textView;
                            String content;
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout == null || (textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) == null || (content = textView.getContent()) == null || !(!StringsKt__StringsKt.isBlank(content))) {
                                return null;
                            }
                            return content;
                        }

                        @Override // X.C0TG1
                        public final List<C2065407wH> LIZ() {
                            TextView textView;
                            String content;
                            TextView textView2;
                            String content2;
                            TextView textView3;
                            String content3;
                            TextView textView4;
                            String content4;
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout != null && (textView4 = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) != null && (content4 = textView4.getContent()) != null && (!StringsKt__StringsKt.isBlank(content4))) {
                                arrayList2.add(content4);
                            }
                            DynamicLayout dynamicLayout2 = this.LIZ;
                            if (dynamicLayout2 != null && (textView3 = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout2, "titleText")) != null && (content3 = textView3.getContent()) != null && (!StringsKt__StringsKt.isBlank(content3))) {
                                arrayList2.add(content3);
                            }
                            DynamicLayout dynamicLayout3 = this.LIZ;
                            if (dynamicLayout3 != null && (textView2 = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout3, "subtitleText")) != null && (content2 = textView2.getContent()) != null && (!StringsKt__StringsKt.isBlank(content2))) {
                                arrayList2.add(content2);
                            }
                            DynamicLayout dynamicLayout4 = this.LIZ;
                            if (dynamicLayout4 != null && (textView = (TextView) DynamicLayoutExtKt.findViewById(dynamicLayout4, "sourceFromText")) != null && (content = textView.getContent()) != null && (!StringsKt__StringsKt.isBlank(content))) {
                                arrayList2.add(content);
                            }
                            arrayList.add(new C2065407wH(35, arrayList2));
                            return arrayList;
                        }

                        {
                            Intrinsics.checkNotNullParameter(baseShortVideoContext, "data");
                            this.LIZ = C0TLH.LIZ(baseShortVideoContext);
                        }
                    };
                case -1074434335:
                    if (pageID.equals("commentSharePostscriptEnhanced")) {
                        return new C0TG1(baseShortVideoContext) { // from class: X.0TLF
                            public final DynamicLayout LIZ;

                            @Override // X.C0TG1
                            public final String LIZIZ() {
                                ImageView imageView;
                                String postscript;
                                DynamicLayout dynamicLayout = this.LIZ;
                                if (dynamicLayout == null || (imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "commentContentText")) == null || (postscript = ImageViewExtraExtKt.getPostscript(imageView)) == null || !(!StringsKt__StringsKt.isBlank(postscript))) {
                                    return null;
                                }
                                return postscript;
                            }

                            @Override // X.C0TG1
                            public final List<C2065407wH> LIZ() {
                                ImageView imageView;
                                String postscript;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new C2065407wH(34, CollectionsKt__CollectionsKt.arrayListOf("查看评论")));
                                DynamicLayout dynamicLayout = this.LIZ;
                                if (dynamicLayout != null && (imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "commentContentText")) != null && (postscript = ImageViewExtraExtKt.getPostscript(imageView)) != null && (!StringsKt__StringsKt.isBlank(postscript))) {
                                    arrayList.add(new C2065407wH(35, CollectionsKt__CollectionsKt.arrayListOf(postscript)));
                                }
                                return arrayList;
                            }

                            {
                                Intrinsics.checkNotNullParameter(baseShortVideoContext, "data");
                                this.LIZ = C0TLH.LIZ(baseShortVideoContext);
                            }
                        };
                    }
                    break;
                case 327663810:
                    if (!pageID.equals("feedSharePostscriptEnhanced")) {
                        return null;
                    }
                    return new C0TG1(baseShortVideoContext) { // from class: X.0TLG
                        public final DynamicLayout LIZ;

                        @Override // X.C0TG1
                        public final String LIZIZ() {
                            ImageView imageView;
                            String postscript;
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout == null || (imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) == null || (postscript = ImageViewExtraExtKt.getPostscript(imageView)) == null || !(!StringsKt__StringsKt.isBlank(postscript))) {
                                return null;
                            }
                            return postscript;
                        }

                        @Override // X.C0TG1
                        public final List<C2065407wH> LIZ() {
                            ImageView imageView;
                            String postscript;
                            ArrayList arrayList = new ArrayList();
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout != null && (imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) != null && (postscript = ImageViewExtraExtKt.getPostscript(imageView)) != null && (!StringsKt__StringsKt.isBlank(postscript))) {
                                arrayList.add(new C2065407wH(35, CollectionsKt__CollectionsKt.arrayListOf(postscript)));
                            }
                            return arrayList;
                        }

                        {
                            Intrinsics.checkNotNullParameter(baseShortVideoContext, "data");
                            this.LIZ = C0TLH.LIZ(baseShortVideoContext);
                        }
                    };
                case 906632628:
                    if (!pageID.equals("liveSharePostscriptEnhanced")) {
                        return null;
                    }
                    return new C0TG1(baseShortVideoContext) { // from class: X.0TLG
                        public final DynamicLayout LIZ;

                        @Override // X.C0TG1
                        public final String LIZIZ() {
                            ImageView imageView;
                            String postscript;
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout == null || (imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) == null || (postscript = ImageViewExtraExtKt.getPostscript(imageView)) == null || !(!StringsKt__StringsKt.isBlank(postscript))) {
                                return null;
                            }
                            return postscript;
                        }

                        @Override // X.C0TG1
                        public final List<C2065407wH> LIZ() {
                            ImageView imageView;
                            String postscript;
                            ArrayList arrayList = new ArrayList();
                            DynamicLayout dynamicLayout = this.LIZ;
                            if (dynamicLayout != null && (imageView = (ImageView) DynamicLayoutExtKt.findViewById(dynamicLayout, "postscriptText")) != null && (postscript = ImageViewExtraExtKt.getPostscript(imageView)) != null && (!StringsKt__StringsKt.isBlank(postscript))) {
                                arrayList.add(new C2065407wH(35, CollectionsKt__CollectionsKt.arrayListOf(postscript)));
                            }
                            return arrayList;
                        }

                        {
                            Intrinsics.checkNotNullParameter(baseShortVideoContext, "data");
                            this.LIZ = C0TLH.LIZ(baseShortVideoContext);
                        }
                    };
            }
        }
        return null;
    }
}
