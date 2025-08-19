package com.bytedance.android.livesdk.drawsomething.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class DrawingSEIData extends Message<DrawingSEIData, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer canvasHeight;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer canvasWidth;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer duration;

    @WireField(adapter = "webcast.sei.DrawingExtra#ADAPTER", tag = 4)
    public final DrawingExtra extra;

    @WireField(adapter = "webcast.sei.DrawingLine#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<DrawingLine> lines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer time;
    public static final ProtoAdapter<DrawingSEIData> ADAPTER = new ProtoAdapter_DrawingSEIData();
    public static final Integer DEFAULT_STATE = 0;
    public static final Integer DEFAULT_TIME = 0;
    public static final Integer DEFAULT_DURATION = 0;
    public static final Integer DEFAULT_CANVASWIDTH = 0;
    public static final Integer DEFAULT_CANVASHEIGHT = 0;

    public static final class ProtoAdapter_DrawingSEIData extends ProtoAdapter<DrawingSEIData> {
        public ProtoAdapter_DrawingSEIData() {
            super(FieldEncoding.LENGTH_DELIMITED, DrawingSEIData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public DrawingSEIData redact(DrawingSEIData drawingSEIData) {
            Builder builderNewBuilder = drawingSEIData.newBuilder();
            Internal.redactElements(builderNewBuilder.lines, DrawingLine.ADAPTER);
            DrawingExtra drawingExtra = builderNewBuilder.extra;
            if (drawingExtra != null) {
                builderNewBuilder.extra = DrawingExtra.ADAPTER.redact(drawingExtra);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DrawingSEIData drawingSEIData) {
            int iEncodedSizeWithTag;
            int iEncodedSizeWithTag2;
            int iEncodedSizeWithTag3;
            int iEncodedSizeWithTag4;
            int iEncodedSizeWithTag5;
            Integer num = drawingSEIData.state;
            int iEncodedSizeWithTag6 = 0;
            if (num != null) {
                iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, num);
            } else {
                iEncodedSizeWithTag = 0;
            }
            Integer num2 = drawingSEIData.time;
            if (num2 != null) {
                iEncodedSizeWithTag2 = ProtoAdapter.INT32.encodedSizeWithTag(2, num2);
            } else {
                iEncodedSizeWithTag2 = 0;
            }
            int iEncodedSizeWithTag7 = iEncodedSizeWithTag + iEncodedSizeWithTag2 + DrawingLine.ADAPTER.asRepeated().encodedSizeWithTag(3, drawingSEIData.lines);
            DrawingExtra drawingExtra = drawingSEIData.extra;
            if (drawingExtra != null) {
                iEncodedSizeWithTag3 = DrawingExtra.ADAPTER.encodedSizeWithTag(4, drawingExtra);
            } else {
                iEncodedSizeWithTag3 = 0;
            }
            int i = iEncodedSizeWithTag7 + iEncodedSizeWithTag3;
            Integer num3 = drawingSEIData.duration;
            if (num3 != null) {
                iEncodedSizeWithTag4 = ProtoAdapter.INT32.encodedSizeWithTag(5, num3);
            } else {
                iEncodedSizeWithTag4 = 0;
            }
            int i2 = i + iEncodedSizeWithTag4;
            Integer num4 = drawingSEIData.canvasWidth;
            if (num4 != null) {
                iEncodedSizeWithTag5 = ProtoAdapter.INT32.encodedSizeWithTag(6, num4);
            } else {
                iEncodedSizeWithTag5 = 0;
            }
            int i3 = i2 + iEncodedSizeWithTag5;
            Integer num5 = drawingSEIData.canvasHeight;
            if (num5 != null) {
                iEncodedSizeWithTag6 = ProtoAdapter.INT32.encodedSizeWithTag(7, num5);
            }
            return i3 + iEncodedSizeWithTag6 + drawingSEIData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DrawingSEIData decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.state(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.time(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.lines.add(DrawingLine.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.extra(DrawingExtra.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.duration(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.canvasWidth(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.canvasHeight(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DrawingSEIData drawingSEIData) {
            Integer num = drawingSEIData.state;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, num);
            }
            Integer num2 = drawingSEIData.time;
            if (num2 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num2);
            }
            DrawingLine.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, drawingSEIData.lines);
            DrawingExtra drawingExtra = drawingSEIData.extra;
            if (drawingExtra != null) {
                DrawingExtra.ADAPTER.encodeWithTag(protoWriter, 4, drawingExtra);
            }
            Integer num3 = drawingSEIData.duration;
            if (num3 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, num3);
            }
            Integer num4 = drawingSEIData.canvasWidth;
            if (num4 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, num4);
            }
            Integer num5 = drawingSEIData.canvasHeight;
            if (num5 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, num5);
            }
            protoWriter.writeBytes(drawingSEIData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<DrawingSEIData, Builder> {
        public Integer canvasHeight;
        public Integer canvasWidth;
        public Integer duration;
        public DrawingExtra extra;
        public List<DrawingLine> lines = Internal.newMutableList();
        public Integer state;
        public Integer time;

        @Override // com.squareup.wire.Message.Builder
        public DrawingSEIData build() {
            return new DrawingSEIData(this.state, this.time, this.lines, this.extra, this.duration, this.canvasWidth, this.canvasHeight, buildUnknownFields());
        }

        public Builder canvasHeight(Integer num) {
            this.canvasHeight = num;
            return this;
        }

        public Builder canvasWidth(Integer num) {
            this.canvasWidth = num;
            return this;
        }

        public Builder duration(Integer num) {
            this.duration = num;
            return this;
        }

        public Builder extra(DrawingExtra drawingExtra) {
            this.extra = drawingExtra;
            return this;
        }

        public Builder state(Integer num) {
            this.state = num;
            return this;
        }

        public Builder time(Integer num) {
            this.time = num;
            return this;
        }

        public Builder lines(List<DrawingLine> list) {
            Internal.checkElementsNotNull(list);
            this.lines = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.state = this.state;
        builder.time = this.time;
        builder.lines = Internal.copyOf("lines", this.lines);
        builder.extra = this.extra;
        builder.duration = this.duration;
        builder.canvasWidth = this.canvasWidth;
        builder.canvasHeight = this.canvasHeight;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Integer num = this.state;
            int iHashCode7 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Integer num2 = this.time;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int iHashCode8 = (((i2 + iHashCode2) * 37) + this.lines.hashCode()) * 37;
            DrawingExtra drawingExtra = this.extra;
            if (drawingExtra != null) {
                iHashCode3 = drawingExtra.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i3 = (iHashCode8 + iHashCode3) * 37;
            Integer num3 = this.duration;
            if (num3 != null) {
                iHashCode4 = num3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (i3 + iHashCode4) * 37;
            Integer num4 = this.canvasWidth;
            if (num4 != null) {
                iHashCode5 = num4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            Integer num5 = this.canvasHeight;
            if (num5 != null) {
                iHashCode7 = num5.hashCode();
            }
            int i6 = i5 + iHashCode7;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.state != null) {
            sb.append(", state=");
            sb.append(this.state);
        }
        if (this.time != null) {
            sb.append(", time=");
            sb.append(this.time);
        }
        if (!this.lines.isEmpty()) {
            sb.append(", lines=");
            sb.append(this.lines);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.duration != null) {
            sb.append(", duration=");
            sb.append(this.duration);
        }
        if (this.canvasWidth != null) {
            sb.append(", canvasWidth=");
            sb.append(this.canvasWidth);
        }
        if (this.canvasHeight != null) {
            sb.append(", canvasHeight=");
            sb.append(this.canvasHeight);
        }
        sb.replace(0, 2, "DrawingSEIData{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DrawingSEIData)) {
            return false;
        }
        DrawingSEIData drawingSEIData = (DrawingSEIData) obj;
        if (unknownFields().equals(drawingSEIData.unknownFields()) && Internal.equals(this.state, drawingSEIData.state) && Internal.equals(this.time, drawingSEIData.time) && this.lines.equals(drawingSEIData.lines) && Internal.equals(this.extra, drawingSEIData.extra) && Internal.equals(this.duration, drawingSEIData.duration) && Internal.equals(this.canvasWidth, drawingSEIData.canvasWidth) && Internal.equals(this.canvasHeight, drawingSEIData.canvasHeight)) {
            return true;
        }
        return false;
    }

    public DrawingSEIData(Integer num, Integer num2, List<DrawingLine> list, DrawingExtra drawingExtra, Integer num3, Integer num4, Integer num5) {
        this(num, num2, list, drawingExtra, num3, num4, num5, ByteString.EMPTY);
    }

    public DrawingSEIData(Integer num, Integer num2, List<DrawingLine> list, DrawingExtra drawingExtra, Integer num3, Integer num4, Integer num5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.state = num;
        this.time = num2;
        this.lines = Internal.immutableCopyOf("lines", list);
        this.extra = drawingExtra;
        this.duration = num3;
        this.canvasWidth = num4;
        this.canvasHeight = num5;
    }
}
